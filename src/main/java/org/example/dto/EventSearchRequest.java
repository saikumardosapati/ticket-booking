package org.example.dto;

import java.time.LocalDate;
import java.util.List;

public record EventSearchRequest(
        String creatorName,
        LocalDate startDate,
        LocalDate endDate,
        List<String> cities) {
}
