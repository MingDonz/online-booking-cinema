
package com.example.bookingservice.dto;

public record UserResponse(
        Long id,
        String fullName,
        String email,
        String phone,
        boolean status) {
}
