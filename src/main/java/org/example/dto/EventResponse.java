package org.example.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EventResponse(
        Long id,
        String title,
        String creatorName,
        String creatorGenre,
        String venueName,
        String city,
        LocalDateTime eventDate,
        BigDecimal price,
        Integer availableSeats,
        String status) {
}
