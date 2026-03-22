package org.example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EventCreateRequest(
        @NotBlank String title,
        @NotNull Long contentCreatorId,
        @NotNull Long venueId,
        @NotNull LocalDateTime eventDate,
        @NotNull @Positive BigDecimal price,
        @NotNull @Positive Integer totalSeats) {
}