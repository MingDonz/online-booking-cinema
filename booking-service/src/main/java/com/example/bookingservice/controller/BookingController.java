
package com.example.bookingservice.controller;

import com.example.bookingservice.dto.BookingRequest;
import com.example.bookingservice.dto.BookingResponse;
import com.example.bookingservice.service.BookingService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    // Dat ve
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponse createBooking(
            @Valid @RequestBody BookingRequest request) {

        return service.createBooking(request);
    }

    // Lay danh sach don dat ve
    @GetMapping
    public List<BookingResponse> getAll() {
        return service.getAll();
    }

    // Lay don dat ve theo ID
    @GetMapping("/{id}")
    public BookingResponse getById(
            @PathVariable Long id) {

        return service.getById(id);
    }
}
