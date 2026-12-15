
package com.example.bookingservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "booking_items")
public class BookingItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "booking_id", nullable = false)
    public Booking booking;

    @Column(name = "showtime_id", nullable = false)
    public Long showtimeId;

    @Column(name = "movie_name", nullable = false)
    public String movieName;

    @Column(nullable = false)
    public Integer quantity;

    @Column(name = "ticket_price", nullable = false)
    public Long ticketPrice;

    @Column(nullable = false)
    public Long subtotal;
}
