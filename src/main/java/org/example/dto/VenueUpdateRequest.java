package org.example.dto;

import jakarta.validation.constraints.Positive;

public record VenueUpdateRequest(
        String name,
        String address,
        String city,
        @Positive Integer capacity) {
}