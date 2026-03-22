package org.example.service.impl;

import org.example.dto.EventCreateRequest;
import org.example.dto.EventResponse;
import org.example.dto.EventUpdateRequest;
import org.example.entity.ContentCreator;
import org.example.entity.Event;
import org.example.entity.Venue;
import org.example.exception.EventNotFoundException;
import org.example.mapper.EventMapper;
import org.example.repository.ContentCreatorRepository;
import org.example.repository.EventElasticsearchRepository;
import org.example.repository.EventRepository;
import org.example.repository.VenueRepository;
import org.example.service.EventCrudService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class EventCrudServiceImpl implements EventCrudService {

    private static final Logger log = LoggerFactory.getLogger(EventCrudServiceImpl.class);

    private final EventRepository eventRepository;
    private final ContentCreatorRepository contentCreatorRepository;
    private final VenueRepository venueRepository;
    private final EventElasticsearchRepository elasticsearchRepository;
    private final EventMapper eventMapper;

    public EventCrudServiceImpl(
            final EventRepository eventRepository,
            final ContentCreatorRepository contentCreatorRepository,
            final VenueRepository venueRepository,
            final EventElasticsearchRepository elasticsearchRepository,
            final EventMapper eventMapper) {
        this.eventRepository = eventRepository;
        this.contentCreatorRepository = contentCreatorRepository;
        this.venueRepository = venueRepository;
        this.elasticsearchRepository = elasticsearchRepository;
        this.eventMapper = eventMapper;
    }

    @Override
    public EventResponse create(final EventCreateRequest request) {
        log.debug("Creating event: title='{}', creatorId={}, venueId={}", request.title(), request.contentCreatorId(), request.venueId());

        final ContentCreator creator = contentCreatorRepository.findById(request.contentCreatorId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "ContentCreator not found with id: " + request.contentCreatorId()));

        final Venue venue = venueRepository.findById(request.venueId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Venue not found with id: " + request.venueId()));

        final Event event = new Event();
        event.setTitle(request.title());
        event.setContentCreator(creator);
        event.setVenue(venue);
        event.setEventDate(request.eventDate());
        event.setPrice(request.price());
        event.setTotalSeats(request.totalSeats());
        event.setAvailableSeats(request.totalSeats());
        event.setStatus("ACTIVE");
        event.setCreatedAt(LocalDateTime.now());

        final Event saved = eventRepository.save(event);
        elasticsearchRepository.save(eventMapper.toDocument(saved));
        log.info("Event created with id: {}", saved.getId());
        return eventMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public EventResponse getById(final Long id) {
        log.debug("Fetching event by id: {}", id);
        return eventRepository.findById(id)
                .map(eventMapper::toResponse)
                .orElseThrow(() -> new EventNotFoundException(id));
    }

    @Override
    public EventResponse update(final Long id, final EventUpdateRequest request) {
        log.debug("Updating event id: {}", id);

        final Event event = eventRepository.findById(id)
                .orElseThrow(() -> new EventNotFoundException(id));

        if (request.title() != null) {
            event.setTitle(request.title());
        }
        if (request.contentCreatorId() != null) {
            final ContentCreator creator = contentCreatorRepository.findById(request.contentCreatorId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "ContentCreator not found with id: " + request.contentCreatorId()));
            event.setContentCreator(creator);
        }
        if (request.venueId() != null) {
            final Venue venue = venueRepository.findById(request.venueId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Venue not found with id: " + request.venueId()));
            event.setVenue(venue);
        }
        if (request.eventDate() != null) {
            event.setEventDate(request.eventDate());
        }
        if (request.price() != null) {
            event.setPrice(request.price());
        }
        if (request.totalSeats() != null) {
            event.setTotalSeats(request.totalSeats());
        }
        if (request.status() != null) {
            event.setStatus(request.status());
        }

        final Event saved = eventRepository.save(event);
        elasticsearchRepository.save(eventMapper.toDocument(saved));
        log.info("Event updated with id: {}", id);
        return eventMapper.toResponse(saved);
    }

    @Override
    public void delete(final Long id) {
        log.debug("Deleting event id: {}", id);
        if (!eventRepository.existsById(id)) {
            throw new EventNotFoundException(id);
        }
        eventRepository.deleteById(id);
        elasticsearchRepository.deleteById(id);
        log.info("Event deleted with id: {}", id);
    }
}