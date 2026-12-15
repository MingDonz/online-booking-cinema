
package com.example.cinemaservice.controller;

import com.example.cinemaservice.entity.Showtime;
import com.example.cinemaservice.service.ShowtimeService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/showtimes")
public class ShowtimeController {

    private final ShowtimeService service;

    public ShowtimeController(
            ShowtimeService service) {
        this.service = service;
    }

    // API lay tat ca suat chieu
    @GetMapping
    public List<Showtime> getAll() {
        return service.getAll();
    }

    // API lay suat chieu theo ID
    @GetMapping("/{id}")
    public Showtime getById(
            @PathVariable Long id) {
        return service.getById(id);
    }
}
