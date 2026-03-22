package org.example.service;

import org.example.dto.VenueCreateRequest;
import org.example.dto.VenueResponse;
import org.example.dto.VenueUpdateRequest;

import java.util.List;

public interface VenueService {

    VenueResponse create(VenueCreateRequest request);

    VenueResponse getById(Long id);

    List<VenueResponse> getAll();

    VenueResponse update(Long id, VenueUpdateRequest request);

    void delete(Long id);
}