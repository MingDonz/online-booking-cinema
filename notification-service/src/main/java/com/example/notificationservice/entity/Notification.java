package com.example.notificationservice.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "booking_id", nullable = false, unique = true)
    public Long bookingId;

    @Column(name = "user_id", nullable = false)
    public Long userId;

    @Column(name = "customer_name", nullable = false)
    public String customerName;

    @Column(nullable = false, length = 500)
    public String message;

    @Column(nullable = false, length = 50)
    public String status = "SENT";

    @Column(name = "created_at", nullable = false)
    public LocalDateTime createdAt = LocalDateTime.now();
}
