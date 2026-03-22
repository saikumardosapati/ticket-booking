package org.example.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EventUpdateRequest(
        String title,
        Long contentCreatorId,
        Long venueId,
        LocalDateTime eventDate,
        BigDecimal price,
        Integer totalSeats,
        String status) {
}