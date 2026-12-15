
package com.example.bookingservice.service;

import com.example.bookingservice.client.CinemaClient;
import com.example.bookingservice.client.UserClient;
import com.example.bookingservice.dto.*;
import com.example.bookingservice.entity.Booking;
import com.example.bookingservice.entity.BookingItem;
import com.example.bookingservice.repository.BookingRepository;

// Bo sung Lab 3
import org.springframework.context.ApplicationEventPublisher;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import feign.FeignException;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository repository;
    private final CinemaClient cinemaClient;
    private final UserClient userClient;

    // Lab 3: Khai bao Event Publisher
    private final ApplicationEventPublisher eventPublisher;

    public BookingService(
            BookingRepository repository,
            CinemaClient cinemaClient,
            UserClient userClient,
            ApplicationEventPublisher eventPublisher) {

        this.repository = repository;
        this.cinemaClient = cinemaClient;
        this.userClient = userClient;

        // Lab 3: Dependency Injection
        this.eventPublisher = eventPublisher;
    }

    // Tao don dat ve
    @Transactional
    public BookingResponse createBooking(BookingRequest request) {

        // 1. Xac minh nguoi dung
        UserResponse user;

        try {
            user = userClient.getUserById(request.userId());
        } catch (FeignException.NotFound ex) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Nguoi dung khong ton tai");
        }

        if (user == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "User Service tra ve du lieu rong");
        }

        if (!user.status()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Tai khoan khong hoat dong");
        }

        // 2. Khoi tao don dat ve
        Booking booking = new Booking();
        booking.userId = user.id();
        booking.customerName = user.fullName();
        booking.status = "CONFIRMED";

        long totalAmount = 0L;

        // 3. Lay thong tin tung suat chieu
        for (BookingItemRequest item : request.items()) {

            ShowtimeResponse showtime;

            try {
                showtime = cinemaClient.getShowtimeById(
                        item.showtimeId());
            } catch (FeignException.NotFound ex) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Suat chieu khong ton tai: "
                                + item.showtimeId());
            }

            if (showtime == null
                    || showtime.price() == null
                    || showtime.price() <= 0) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY,
                        "Thong tin gia ve khong hop le");
            }

            // 4. Tinh thanh tien
            long subtotal;

            try {
                subtotal = Math.multiplyExact(
                        showtime.price(),
                        item.quantity().longValue());

                totalAmount = Math.addExact(
                        totalAmount,
                        subtotal);
            } catch (ArithmeticException ex) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Tong tien vuot gioi han cho phep");
            }

            // 5. Tao chi tiet dat ve
            BookingItem bookingItem = new BookingItem();

            bookingItem.showtimeId = showtime.id();
            bookingItem.movieName = showtime.movieName();
            bookingItem.quantity = item.quantity();
            bookingItem.ticketPrice = showtime.price();
            bookingItem.subtotal = subtotal;

            booking.addItem(bookingItem);
        }

        // 6. Tinh tong tien don dat ve
        booking.totalAmount = totalAmount;

        // 7. Chi luu sau khi xac minh thanh cong
        Booking savedBooking = repository.save(booking);

        // ==========================================
        // LAB 3 - GIAO TIEP BAT DONG BO
        // ==========================================

        // 8. Tao su kien dat ve thanh cong
        BookingCreatedEvent event = new BookingCreatedEvent(
                savedBooking.id,
                savedBooking.userId,
                savedBooking.customerName,
                savedBooking.totalAmount);

        // 9. Phat su kien noi bo
        // BookingEventPublisher se gui RabbitMQ sau commit
        eventPublisher.publishEvent(event);

        // 10. Tra ve ket qua dat ve
        return toResponse(savedBooking);
    }

    // Lay danh sach don dat ve
    @Transactional(readOnly = true)
    public List<BookingResponse> getAll() {

        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Lay don dat ve theo ID
    @Transactional(readOnly = true)
    public BookingResponse getById(Long id) {

        Booking booking = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Don dat ve khong ton tai"));

        return toResponse(booking);
    }

    // Chuyen Entity sang record DTO
    private BookingResponse toResponse(Booking booking) {

        List<BookingItemResponse> items = booking.items
                .stream()
                .map(item -> new BookingItemResponse(
                        item.id,
                        item.showtimeId,
                        item.movieName,
                        item.quantity,
                        item.ticketPrice,
                        item.subtotal))
                .toList();

        return new BookingResponse(
                booking.id,
                booking.userId,
                booking.customerName,
                booking.totalAmount,
                booking.status,
                booking.createdAt,
                items);
    }
}
