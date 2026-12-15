
package com.example.bookingservice.dto;

import java.time.LocalDateTime;
import java.util.List;

public record BookingResponse(
        Long id,
        Long userId,
        String customerName,
        Long totalAmount,
        String status,
        LocalDateTime createdAt,
        List<BookingItemResponse> items) {
}
