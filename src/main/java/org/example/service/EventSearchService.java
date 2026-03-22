package org.example.service;

import org.example.dto.EventResponse;
import org.example.dto.EventSearchRequest;

import java.util.List;

public interface EventSearchService {

    List<EventResponse> search(EventSearchRequest request);
}
