package org.example.service.impl;

import org.example.dto.ContentCreatorCreateRequest;
import org.example.dto.ContentCreatorResponse;
import org.example.dto.ContentCreatorResponse.PersonSummary;
import org.example.dto.ContentCreatorUpdateRequest;
import org.example.entity.ContentCreator;
import org.example.entity.Person;
import org.example.exception.ContentCreatorNotFoundException;
import org.example.repository.ContentCreatorRepository;
import org.example.repository.PersonRepository;
import org.example.service.ContentCreatorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ContentCreatorServiceImpl implements ContentCreatorService {

    private static final Logger log = LoggerFactory.getLogger(ContentCreatorServiceImpl.class);

    private final ContentCreatorRepository contentCreatorRepository;
    private final PersonRepository personRepository;

    public ContentCreatorServiceImpl(
            final ContentCreatorRepository contentCreatorRepository,
            final PersonRepository personRepository) {
        this.contentCreatorRepository = contentCreatorRepository;
        this.personRepository = personRepository;
    }

    @Override
    public ContentCreatorResponse create(final ContentCreatorCreateRequest request) {
        log.debug("Creating content creator: name='{}'", request.name());

        final ContentCreator creator = new ContentCreator();
        creator.setName(request.name());
        creator.setBio(request.bio());
        creator.setGenre(request.genre());
        creator.setContentType(request.contentType());
        creator.setCreatedAt(LocalDateTime.now());

        if (request.personId() != null) {
            final Person person = personRepository.findById(request.personId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Person not found with id: " + request.personId()));
            creator.setPerson(person);
        }

        final ContentCreatorResponse response = toResponse(contentCreatorRepository.save(creator));
        log.info("Content creator created with id: {}", response.id());
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public ContentCreatorResponse getById(final Long id) {
        log.debug("Fetching content creator by id: {}", id);
        return contentCreatorRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ContentCreatorNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContentCreatorResponse> getAll() {
        log.debug("Fetching all content creators");
        final List<ContentCreatorResponse> results = contentCreatorRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
        log.debug("Found {} content creator(s)", results.size());
        return results;
    }

    @Override
    public ContentCreatorResponse update(final Long id, final ContentCreatorUpdateRequest request) {
        log.debug("Updating content creator id: {}", id);

        final ContentCreator creator = contentCreatorRepository.findById(id)
                .orElseThrow(() -> new ContentCreatorNotFoundException(id));

        if (request.name() != null) {
            creator.setName(request.name());
        }
        if (request.bio() != null) {
            creator.setBio(request.bio());
        }
        if (request.genre() != null) {
            creator.setGenre(request.genre());
        }
        if (request.contentType() != null) {
            creator.setContentType(request.contentType());
        }
        if (request.personId() != null) {
            final Person person = personRepository.findById(request.personId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Person not found with id: " + request.personId()));
            creator.setPerson(person);
        }

        final ContentCreatorResponse response = toResponse(contentCreatorRepository.save(creator));
        log.info("Content creator updated with id: {}", id);
        return response;
    }

    @Override
    public void delete(final Long id) {
        log.debug("Deleting content creator id: {}", id);
        if (!contentCreatorRepository.existsById(id)) {
            throw new ContentCreatorNotFoundException(id);
        }
        contentCreatorRepository.deleteById(id);
        log.info("Content creator deleted with id: {}", id);
    }

    private ContentCreatorResponse toResponse(final ContentCreator creator) {
        final PersonSummary personSummary = creator.getPerson() != null
                ? new PersonSummary(
                        creator.getPerson().getId(),
                        creator.getPerson().getFirstName(),
                        creator.getPerson().getLastName(),
                        creator.getPerson().getEmail())
                : null;

        return new ContentCreatorResponse(
                creator.getId(),
                creator.getName(),
                creator.getBio(),
                creator.getGenre(),
                creator.getContentType(),
                personSummary,
                creator.getCreatedAt());
    }
}