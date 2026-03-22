package org.example.mapper;

import org.example.document.EventDocument;
import org.example.dto.EventResponse;
import org.example.entity.Event;
import org.springframework.stereotype.Component;

@Component
public class EventMapper {

    public EventResponse toResponse(final Event event) {
        return new EventResponse(
                event.getId(),
                event.getTitle(),
                event.getContentCreator().getName(),
                event.getContentCreator().getGenre(),
                event.getVenue().getName(),
                event.getVenue().getCity(),
                event.getEventDate(),
                event.getPrice(),
                event.getAvailableSeats(),
                event.getStatus()
        );
    }

    public EventDocument toDocument(final Event event) {
        final EventDocument doc = new EventDocument();
        doc.setId(event.getId());
        doc.setTitle(event.getTitle());
        doc.setCreatorName(event.getContentCreator().getName());
        doc.setCreatorGenre(event.getContentCreator().getGenre());
        doc.setVenueName(event.getVenue().getName());
        doc.setCity(event.getVenue().getCity() != null ? event.getVenue().getCity().toLowerCase() : null);
        doc.setEventDate(event.getEventDate());
        doc.setPrice(event.getPrice());
        doc.setAvailableSeats(event.getAvailableSeats());
        doc.setStatus(event.getStatus());
        return doc;
    }

    public EventResponse toResponse(final EventDocument doc) {
        return new EventResponse(
                doc.getId(),
                doc.getTitle(),
                doc.getCreatorName(),
                doc.getCreatorGenre(),
                doc.getVenueName(),
                doc.getCity(),
                doc.getEventDate(),
                doc.getPrice(),
                doc.getAvailableSeats(),
                doc.getStatus()
        );
    }
}