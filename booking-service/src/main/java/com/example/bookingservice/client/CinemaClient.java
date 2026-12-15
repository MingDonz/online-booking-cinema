
package com.example.bookingservice.client;

import com.example.bookingservice.dto.ShowtimeResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "cinema-service")
public interface CinemaClient {

    @GetMapping("/api/showtimes/{id}")
    ShowtimeResponse getShowtimeById(
            @PathVariable("id") Long id);
}
