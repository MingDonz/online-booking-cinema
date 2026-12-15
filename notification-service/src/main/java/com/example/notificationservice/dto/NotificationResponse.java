
package com.example.notificationservice.dto;

import java.time.LocalDateTime;

public record NotificationResponse(
        Long id,
        Long bookingId,
        Long userId,
        String customerName,
        String message,
        String status,
        LocalDateTime createdAt) {
}
