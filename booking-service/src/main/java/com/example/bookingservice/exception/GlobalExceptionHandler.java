
package com.example.bookingservice.exception;

import feign.FeignException;
import feign.RetryableException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.SocketTimeoutException;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Loi du lieu dau vao
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(
            MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(error -> error.getField() + ": "
                        + error.getDefaultMessage())
                .orElse("Du lieu khong hop le");

        return ResponseEntity.badRequest().body(
                Map.of(
                        "status", 400,
                        "message", message));
    }

    // Loi nghiep vu
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> handleBusiness(
            ResponseStatusException ex) {

        return ResponseEntity.status(ex.getStatusCode())
                .body(Map.of(
                        "status", ex.getStatusCode().value(),
                        "message", ex.getReason() == null
                                ? "Yeu cau that bai"
                                : ex.getReason()));
    }

    // Service khong ket noi duoc hoac timeout
    @ExceptionHandler(RetryableException.class)
    public ResponseEntity<Map<String, Object>> handleConnection(
            RetryableException ex) {

        Throwable cause = ex;

        while (cause != null) {

            if (cause instanceof SocketTimeoutException) {
                return ResponseEntity.status(
                        HttpStatus.GATEWAY_TIMEOUT).body(
                                Map.of(
                                        "status", 504,
                                        "message", "Service phan hoi qua lau"));
            }

            cause = cause.getCause();
        }

        return ResponseEntity.status(
                HttpStatus.SERVICE_UNAVAILABLE).body(
                        Map.of(
                                "status", 503,
                                "message", "Khong the ket noi den service"));
    }

    // Loi HTTP tu service khac
    @ExceptionHandler(FeignException.class)
    public ResponseEntity<Map<String, Object>> handleFeign(
            FeignException ex) {

        return ResponseEntity.status(
                HttpStatus.BAD_GATEWAY).body(
                        Map.of(
                                "status", 502,
                                "message", "Loi phan hoi tu service khac"));
    }
}
