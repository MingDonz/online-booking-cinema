package com.example.bookingservice.dto;

public record BookingCreatedEvent(
        Long bookingId,
        Long userId,
        String customerName,
        Long totalAmount) {
}