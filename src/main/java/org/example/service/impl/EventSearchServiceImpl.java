package org.example.service.impl;

import co.elastic.clients.elasticsearch._types.FieldValue;
import co.elastic.clients.elasticsearch._types.query_dsl.BoolQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.MatchQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.RangeQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.TermsQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.TermsQueryField;
import co.elastic.clients.json.JsonData;
import org.example.document.EventDocument;
import org.example.dto.EventResponse;
import org.example.dto.EventSearchRequest;
import org.example.mapper.EventMapper;
import org.example.service.EventSearchService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class EventSearchServiceImpl implements EventSearchService {

    private static final Logger log = LoggerFactory.getLogger(EventSearchServiceImpl.class);
    private static final DateTimeFormatter ES_DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    private final ElasticsearchOperations elasticsearchOperations;
    private final EventMapper eventMapper;

    public EventSearchServiceImpl(
            final ElasticsearchOperations elasticsearchOperations,
            final EventMapper eventMapper) {
        this.elasticsearchOperations = elasticsearchOperations;
        this.eventMapper = eventMapper;
    }

    @Override
    public List<EventResponse> search(final EventSearchRequest request) {
        log.debug("Searching events: creatorName={}, startDate={}, endDate={}, cities={}",
                request.creatorName(), request.startDate(), request.endDate(), request.cities());

        final BoolQuery.Builder bool = new BoolQuery.Builder();

        if (request.creatorName() != null && !request.creatorName().isBlank()) {
            final String name = request.creatorName();
            bool.must(MatchQuery.of(m -> m
                    .field("creatorName")
                    .query(FieldValue.of(f -> f.stringValue(name))))._toQuery());
        }

        if (request.startDate() != null) {
            final String start = request.startDate().atStartOfDay().format(ES_DATE_FORMAT);
            bool.filter(RangeQuery.of(r -> r
                    .untyped(u -> u.field("eventDate")
                            .gte(JsonData.of(start))))._toQuery());
        }

        if (request.endDate() != null) {
            final String end = request.endDate().atTime(23, 59, 59).format(ES_DATE_FORMAT);
            bool.filter(RangeQuery.of(r -> r
                    .untyped(u -> u.field("eventDate")
                            .lte(JsonData.of(end))))._toQuery());
        }

        if (request.cities() != null && !request.cities().isEmpty()) {
            final List<FieldValue> cityValues = request.cities().stream()
                    .map(c -> FieldValue.of(f -> f.stringValue(c.toLowerCase())))
                    .toList();
            bool.filter(TermsQuery.of(t -> t
                    .field("city")
                    .terms(TermsQueryField.of(f -> f.value(cityValues))))._toQuery());
        }

        final NativeQuery nativeQuery = NativeQuery.builder()
                .withQuery(bool.build()._toQuery())
                .build();

        final List<EventResponse> results = elasticsearchOperations.search(nativeQuery, EventDocument.class)
                .stream()
                .map(hit -> eventMapper.toResponse(hit.getContent()))
                .toList();

        log.debug("Event search returned {} result(s)", results.size());
        return results;
    }
}