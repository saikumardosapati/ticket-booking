package org.example.dto;

import jakarta.validation.constraints.Email;

public record PersonUpdateRequest(
        String firstName,
        String lastName,
        @Email String email,
        String phone) {
}