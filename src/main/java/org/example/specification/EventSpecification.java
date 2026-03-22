package org.example.specification;

import org.example.dto.EventSearchRequest;
import org.example.entity.Event;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.List;

/**
 * Encapsulates all filter predicates for Event queries.
 * Each filter is independent — new criteria can be added without modifying existing methods (OCP).
 * Null / empty parameters are treated as "no filter" by Specification.where/and.
 */
public final class EventSpecification {

    private EventSpecification() {}

    public static Specification<Event> from(EventSearchRequest request) {
        return Specification
                .where(hasCreatorName(request.creatorName()))
                .and(onOrAfterDate(request.startDate()))
                .and(onOrBeforeDate(request.endDate()))
                .and(inCities(request.cities()));
    }

    private static Specification<Event> hasCreatorName(String creatorName) {
        if (creatorName == null || creatorName.isBlank()) return null;
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("contentCreator").get("name")),
                        "%" + creatorName.toLowerCase() + "%");
    }

    private static Specification<Event> onOrAfterDate(LocalDate startDate) {
        if (startDate == null) return null;
        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(root.get("eventDate"), startDate.atStartOfDay());
    }

    private static Specification<Event> onOrBeforeDate(LocalDate endDate) {
        if (endDate == null) return null;
        return (root, query, cb) ->
                cb.lessThanOrEqualTo(root.get("eventDate"), endDate.atTime(23, 59, 59));
    }

    private static Specification<Event> inCities(List<String> cities) {
        if (cities == null || cities.isEmpty()) return null;
        return (root, query, cb) -> {
            List<String> lowerCities = cities.stream().map(String::toLowerCase).toList();
            return cb.lower(root.get("venue").get("city")).in(lowerCities);
        };
    }
}
