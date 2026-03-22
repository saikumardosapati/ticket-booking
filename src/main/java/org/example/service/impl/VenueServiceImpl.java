package org.example.service.impl;

import org.example.dto.VenueCreateRequest;
import org.example.dto.VenueResponse;
import org.example.dto.VenueUpdateRequest;
import org.example.entity.Venue;
import org.example.exception.VenueNotFoundException;
import org.example.repository.VenueRepository;
import org.example.service.VenueService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class VenueServiceImpl implements VenueService {

    private static final Logger log = LoggerFactory.getLogger(VenueServiceImpl.class);

    private final VenueRepository venueRepository;

    public VenueServiceImpl(final VenueRepository venueRepository) {
        this.venueRepository = venueRepository;
    }

    @Override
    public VenueResponse create(final VenueCreateRequest request) {
        log.debug("Creating venue: name='{}', city='{}'", request.name(), request.city());

        final Venue venue = new Venue();
        venue.setName(request.name());
        venue.setAddress(request.address());
        venue.setCity(request.city());
        venue.setCapacity(request.capacity());

        final VenueResponse response = toResponse(venueRepository.save(venue));
        log.info("Venue created with id: {}", response.id());
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public VenueResponse getById(final Long id) {
        log.debug("Fetching venue by id: {}", id);
        return venueRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new VenueNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VenueResponse> getAll() {
        log.debug("Fetching all venues");
        final List<VenueResponse> results = venueRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
        log.debug("Found {} venue(s)", results.size());
        return results;
    }

    @Override
    public VenueResponse update(final Long id, final VenueUpdateRequest request) {
        log.debug("Updating venue id: {}", id);

        final Venue venue = venueRepository.findById(id)
                .orElseThrow(() -> new VenueNotFoundException(id));

        if (request.name() != null) {
            venue.setName(request.name());
        }
        if (request.address() != null) {
            venue.setAddress(request.address());
        }
        if (request.city() != null) {
            venue.setCity(request.city());
        }
        if (request.capacity() != null) {
            venue.setCapacity(request.capacity());
        }

        final VenueResponse response = toResponse(venueRepository.save(venue));
        log.info("Venue updated with id: {}", id);
        return response;
    }

    @Override
    public void delete(final Long id) {
        log.debug("Deleting venue id: {}", id);
        if (!venueRepository.existsById(id)) {
            throw new VenueNotFoundException(id);
        }
        venueRepository.deleteById(id);
        log.info("Venue deleted with id: {}", id);
    }

    private VenueResponse toResponse(final Venue venue) {
        return new VenueResponse(
                venue.getId(),
                venue.getName(),
                venue.getAddress(),
                venue.getCity(),
                venue.getCapacity());
    }
}