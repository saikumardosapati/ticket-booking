package org.example.service;

import org.example.dto.ContentCreatorCreateRequest;
import org.example.dto.ContentCreatorResponse;
import org.example.dto.ContentCreatorUpdateRequest;

import java.util.List;

public interface ContentCreatorService {

    ContentCreatorResponse create(ContentCreatorCreateRequest request);

    ContentCreatorResponse getById(Long id);

    List<ContentCreatorResponse> getAll();

    ContentCreatorResponse update(Long id, ContentCreatorUpdateRequest request);

    void delete(Long id);
}