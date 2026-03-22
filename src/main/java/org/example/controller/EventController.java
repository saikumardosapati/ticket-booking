package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.EventCreateRequest;
import org.example.dto.EventResponse;
import org.example.dto.EventSearchRequest;
import org.example.dto.EventUpdateRequest;
import org.example.service.EventCrudService;
import org.example.service.EventSearchService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private static final Logger log = LoggerFactory.getLogger(EventController.class);

    private final EventSearchService eventSearchService;
    private final EventCrudService eventCrudService;

    public EventController(
            final EventSearchService eventSearchService,
            final EventCrudService eventCrudService) {
        this.eventSearchService = eventSearchService;
        this.eventCrudService = eventCrudService;
    }

    @GetMapping("/search")
    public ResponseEntity<List<EventResponse>> search(
            @RequestParam(required = false) String creatorName,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) List<String> cities) {
        log.debug("GET /api/events/search — creatorName={}, startDate={}, endDate={}, cities={}", creatorName, startDate, endDate, cities);
        final EventSearchRequest request = new EventSearchRequest(creatorName, startDate, endDate, cities);
        return ResponseEntity.ok(eventSearchService.search(request));
    }

    @PostMapping
    public ResponseEntity<EventResponse> create(@Valid @RequestBody final EventCreateRequest request) {
        log.info("POST /api/events — creating event '{}'", request.title());
        return ResponseEntity.status(HttpStatus.CREATED).body(eventCrudService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventResponse> getById(@PathVariable final Long id) {
        log.debug("GET /api/events/{}", id);
        return ResponseEntity.ok(eventCrudService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventResponse> update(
            @PathVariable final Long id,
            @RequestBody final EventUpdateRequest request) {
        log.info("PUT /api/events/{} — updating event", id);
        return ResponseEntity.ok(eventCrudService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable final Long id) {
        log.info("DELETE /api/events/{}", id);
        eventCrudService.delete(id);
        return ResponseEntity.noContent().build();
    }
}