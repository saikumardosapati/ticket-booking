package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.ContentCreatorCreateRequest;
import org.example.dto.ContentCreatorResponse;
import org.example.dto.ContentCreatorUpdateRequest;
import org.example.service.ContentCreatorService;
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
@RequestMapping("/api/content-creators")
public class ContentCreatorController {

    private static final Logger log = LoggerFactory.getLogger(ContentCreatorController.class);

    private final ContentCreatorService contentCreatorService;

    public ContentCreatorController(final ContentCreatorService contentCreatorService) {
        this.contentCreatorService = contentCreatorService;
    }

    @PostMapping
    public ResponseEntity<ContentCreatorResponse> create(
            @Valid @RequestBody final ContentCreatorCreateRequest request) {
        log.info("POST /api/content-creators — creating content creator '{}'", request.name());
        return ResponseEntity.status(HttpStatus.CREATED).body(contentCreatorService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContentCreatorResponse> getById(@PathVariable final Long id) {
        log.debug("GET /api/content-creators/{}", id);
        return ResponseEntity.ok(contentCreatorService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<ContentCreatorResponse>> getAll() {
        log.debug("GET /api/content-creators — fetching all");
        return ResponseEntity.ok(contentCreatorService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContentCreatorResponse> update(
            @PathVariable final Long id,
            @RequestBody final ContentCreatorUpdateRequest request) {
        log.info("PUT /api/content-creators/{} — updating content creator", id);
        return ResponseEntity.ok(contentCreatorService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable final Long id) {
        log.info("DELETE /api/content-creators/{}", id);
        contentCreatorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}