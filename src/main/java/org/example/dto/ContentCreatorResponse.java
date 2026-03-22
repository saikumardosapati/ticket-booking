package org.example.dto;

import java.time.LocalDateTime;

public record ContentCreatorResponse(
        Long id,
        String name,
        String bio,
        String genre,
        String contentType,
        PersonSummary person,
        LocalDateTime createdAt) {

    public record PersonSummary(Long id, String firstName, String lastName, String email) {
    }
}