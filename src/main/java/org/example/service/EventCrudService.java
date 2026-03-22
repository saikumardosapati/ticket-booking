package org.example.service;

import org.example.dto.EventCreateRequest;
import org.example.dto.EventResponse;
import org.example.dto.EventUpdateRequest;

public interface EventCrudService {

    EventResponse create(EventCreateRequest request);

    EventResponse getById(Long id);

    EventResponse update(Long id, EventUpdateRequest request);

    void delete(Long id);
}