
package com.example.notificationservice.controller;

import com.example.notificationservice.dto.NotificationResponse;
import com.example.notificationservice.service.NotificationService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    // Lay tat ca thong bao
    @GetMapping
    public List<NotificationResponse> getAll() {
        return service.getAll();
    }

    // Lay thong bao theo ID
    @GetMapping("/{id}")
    public NotificationResponse getById(
            @PathVariable("id") Long id) {
        return service.getById(id);
    }

    // Lay thong bao theo nguoi dung
    @GetMapping("/user/{userId}")
    public List<NotificationResponse> getByUserId(
            @PathVariable("userId") Long userId) {
        return service.getByUserId(userId);
    }
}
