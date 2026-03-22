package org.example.dto;

public record ContentCreatorUpdateRequest(
        String name,
        String bio,
        String genre,
        String contentType,
        Long personId) {
}