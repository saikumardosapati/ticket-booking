package org.example.dto;

public record VenueResponse(
        Long id,
        String name,
        String address,
        String city,
        Integer capacity) {
}