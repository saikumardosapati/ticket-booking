package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.VenueCreateRequest;
import org.example.dto.VenueResponse;
import org.example.dto.VenueUpdateRequest;
import org.example.service.VenueService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/venues")
public class VenueController {

    private static final Logger log = LoggerFactory.getLogger(VenueController.class);

    private final VenueService venueService;

    public VenueController(final VenueService venueService) {
        this.venueService = venueService;
    }

    @PostMapping
    public ResponseEntity<VenueResponse> create(@Valid @RequestBody final VenueCreateRequest request) {
        log.info("POST /api/venues — creating venue '{}'", request.name());
        return ResponseEntity.status(HttpStatus.CREATED).body(venueService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VenueResponse> getById(@PathVariable final Long id) {
        log.debug("GET /api/venues/{}", id);
        return ResponseEntity.ok(venueService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<VenueResponse>> getAll() {
        log.debug("GET /api/venues — fetching all");
        return ResponseEntity.ok(venueService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<VenueResponse> update(
            @PathVariable final Long id,
            @Valid @RequestBody final VenueUpdateRequest request) {
        log.info("PUT /api/venues/{} — updating venue", id);
        return ResponseEntity.ok(venueService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable final Long id) {
        log.info("DELETE /api/venues/{}", id);
        venueService.delete(id);
        return ResponseEntity.noContent().build();
    }
}