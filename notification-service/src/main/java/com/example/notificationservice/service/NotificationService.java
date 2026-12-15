
package com.example.notificationservice.service;

import com.example.notificationservice.dto.BookingCreatedEvent;
import com.example.notificationservice.dto.NotificationResponse;
import com.example.notificationservice.entity.Notification;
import com.example.notificationservice.repository.NotificationRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository repository;

    public NotificationService(
            NotificationRepository repository) {
        this.repository = repository;
    }

    // Tao thong bao khi nhan Message
    @Transactional
    public void createNotification(BookingCreatedEvent event) {

        if (repository.existsByBookingId(event.bookingId())) {
            return;
        }

        Notification notification = new Notification();

        notification.bookingId = event.bookingId();
        notification.userId = event.userId();
        notification.customerName = event.customerName();

        notification.message = "Khach hang " + event.customerName()
                + " da dat ve thanh cong. Ma don: "
                + event.bookingId()
                + ". Tong tien: "
                + event.totalAmount() + " VND.";

        notification.status = "CREATED";
        notification.createdAt = LocalDateTime.now();

        repository.save(notification);
    }

    // Lay tat ca thong bao
    @Transactional(readOnly = true)
    public List<NotificationResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Lay thong bao theo ID
    @Transactional(readOnly = true)
    public NotificationResponse getById(Long id) {
        Notification notification = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Thong bao khong ton tai"));

        return toResponse(notification);
    }

    // Lay thong bao theo User ID
    @Transactional(readOnly = true)
    public List<NotificationResponse> getByUserId(Long userId) {
        return repository.findByUserId(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Chuyen Entity sang DTO
    private NotificationResponse toResponse(
            Notification notification) {

        return new NotificationResponse(
                notification.id,
                notification.bookingId,
                notification.userId,
                notification.customerName,
                notification.message,
                notification.status,
                notification.createdAt);
    }
}
