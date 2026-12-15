
package com.example.bookingservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record BookingRequest(

        @NotNull(message = "Ma nguoi dung khong duoc trong") @Positive Long userId,

        @NotEmpty(message = "Danh sach ve khong duoc trong") List<@NotNull @Valid BookingItemRequest> items

) {
}
