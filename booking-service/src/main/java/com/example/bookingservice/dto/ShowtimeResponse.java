
package com.example.bookingservice.dto;

public record ShowtimeResponse(
        Long id,
        String movieName,
        String cinemaName,
        String roomName,
        String startTime,
        Long price) {
}
