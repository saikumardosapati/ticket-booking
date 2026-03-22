package org.example.dto;

import java.time.LocalDateTime;

public record PersonResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        LocalDateTime createdAt) {
}