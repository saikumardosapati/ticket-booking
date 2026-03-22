package org.example.dto;

import jakarta.validation.constraints.NotBlank;

public record ContentCreatorCreateRequest(
        @NotBlank String name,
        String bio,
        String genre,
        String contentType,
        Long personId) {
}