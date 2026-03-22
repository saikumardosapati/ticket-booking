package org.example.service.impl;

import org.example.dto.PersonCreateRequest;
import org.example.dto.PersonResponse;
import org.example.dto.PersonUpdateRequest;
import org.example.entity.Person;
import org.example.exception.PersonNotFoundException;
import org.example.repository.PersonRepository;
import org.example.service.PersonService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class PersonServiceImpl implements PersonService {

    private static final Logger log = LoggerFactory.getLogger(PersonServiceImpl.class);

    private final PersonRepository personRepository;

    public PersonServiceImpl(final PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public PersonResponse create(final PersonCreateRequest request) {
        log.debug("Creating person: firstName='{}', lastName='{}'", request.firstName(), request.lastName());

        if (personRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("A person with email '" + request.email() + "' already exists");
        }

        final Person person = new Person();
        person.setFirstName(request.firstName());
        person.setLastName(request.lastName());
        person.setEmail(request.email());
        person.setPhone(request.phone());
        person.setCreatedAt(LocalDateTime.now());

        final PersonResponse response = toResponse(personRepository.save(person));
        log.info("Person created with id: {}", response.id());
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public PersonResponse getById(final Long id) {
        log.debug("Fetching person by id: {}", id);
        return personRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new PersonNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PersonResponse> getAll() {
        log.debug("Fetching all persons");
        final List<PersonResponse> results = personRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
        log.debug("Found {} person(s)", results.size());
        return results;
    }

    @Override
    public PersonResponse update(final Long id, final PersonUpdateRequest request) {
        log.debug("Updating person id: {}", id);

        final Person person = personRepository.findById(id)
                .orElseThrow(() -> new PersonNotFoundException(id));

        if (request.email() != null && personRepository.existsByEmailAndIdNot(request.email(), id)) {
            throw new IllegalArgumentException("A person with email '" + request.email() + "' already exists");
        }

        if (request.firstName() != null) {
            person.setFirstName(request.firstName());
        }
        if (request.lastName() != null) {
            person.setLastName(request.lastName());
        }
        if (request.email() != null) {
            person.setEmail(request.email());
        }
        if (request.phone() != null) {
            person.setPhone(request.phone());
        }

        final PersonResponse response = toResponse(personRepository.save(person));
        log.info("Person updated with id: {}", id);
        return response;
    }

    @Override
    public void delete(final Long id) {
        log.debug("Deleting person id: {}", id);
        if (!personRepository.existsById(id)) {
            throw new PersonNotFoundException(id);
        }
        personRepository.deleteById(id);
        log.info("Person deleted with id: {}", id);
    }

    private PersonResponse toResponse(final Person person) {
        return new PersonResponse(
                person.getId(),
                person.getFirstName(),
                person.getLastName(),
                person.getEmail(),
                person.getPhone(),
                person.getCreatedAt());
    }
}