
package com.example.bookingservice.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BookingItemRequest(

        @NotNull(message = "Ma suat chieu khong duoc trong") @Positive Long showtimeId,

        @NotNull(message = "So luong khong duoc trong") @Positive(message = "So luong ve phai lon hon 0") Integer quantity

) {
}
