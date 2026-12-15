package com.example.notificationservice.dto;

import java.time.LocalDateTime;

public record BookingCreatedEvent(
        Long bookingId,
        Long userId,
        String customerName,
        Long totalAmount,
        String status,
        LocalDateTime createdAt) {
}
