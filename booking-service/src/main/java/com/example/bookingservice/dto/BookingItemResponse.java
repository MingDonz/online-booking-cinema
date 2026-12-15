
package com.example.bookingservice.dto;

public record BookingItemResponse(
        Long id,
        Long showtimeId,
        String movieName,
        Integer quantity,
        Long ticketPrice,
        Long subtotal) {
}
