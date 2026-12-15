
package com.example.cinemaservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "showtimes")
public class Showtime {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "movie_name", nullable = false)
    public String movieName;

    @Column(name = "cinema_name", nullable = false)
    public String cinemaName;

    @Column(name = "room_name", nullable = false)
    public String roomName;

    @Column(name = "start_time", nullable = false)
    public String startTime;

    @Column(nullable = false)
    public Long price;
}
