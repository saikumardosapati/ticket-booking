package org.example.service;

import org.example.dto.PersonCreateRequest;
import org.example.dto.PersonResponse;
import org.example.dto.PersonUpdateRequest;

import java.util.List;

public interface PersonService {

    PersonResponse create(PersonCreateRequest request);

    PersonResponse getById(Long id);

    List<PersonResponse> getAll();

    PersonResponse update(Long id, PersonUpdateRequest request);

    void delete(Long id);
}