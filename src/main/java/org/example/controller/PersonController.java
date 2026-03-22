package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.PersonCreateRequest;
import org.example.dto.PersonResponse;
import org.example.dto.PersonUpdateRequest;
import org.example.service.PersonService;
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
@RequestMapping("/api/persons")
public class PersonController {

    private static final Logger log = LoggerFactory.getLogger(PersonController.class);

    private final PersonService personService;

    public PersonController(final PersonService personService) {
        this.personService = personService;
    }

    @PostMapping
    public ResponseEntity<PersonResponse> create(@Valid @RequestBody final PersonCreateRequest request) {
        log.info("POST /api/persons — creating person '{} {}'", request.firstName(), request.lastName());
        return ResponseEntity.status(HttpStatus.CREATED).body(personService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonResponse> getById(@PathVariable final Long id) {
        log.debug("GET /api/persons/{}", id);
        return ResponseEntity.ok(personService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<PersonResponse>> getAll() {
        log.debug("GET /api/persons — fetching all");
        return ResponseEntity.ok(personService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonResponse> update(
            @PathVariable final Long id,
            @Valid @RequestBody final PersonUpdateRequest request) {
        log.info("PUT /api/persons/{} — updating person", id);
        return ResponseEntity.ok(personService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable final Long id) {
        log.info("DELETE /api/persons/{}", id);
        personService.delete(id);
        return ResponseEntity.noContent().build();
    }
}