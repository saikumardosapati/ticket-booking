package org.example.repository;

import org.example.document.EventDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface EventElasticsearchRepository extends ElasticsearchRepository<EventDocument, Long> {
}