
package com.example.cinemaservice.service;

import com.example.cinemaservice.entity.Showtime;
import com.example.cinemaservice.repository.ShowtimeRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ShowtimeService {

    private final ShowtimeRepository repository;

    public ShowtimeService(
            ShowtimeRepository repository) {
        this.repository = repository;
    }

    // Lay tat ca suat chieu
    public List<Showtime> getAll() {
        return repository.findAll();
    }

    // Lay suat chieu theo ID
    public Showtime getById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Suat chieu khong ton tai"));
    }
}
