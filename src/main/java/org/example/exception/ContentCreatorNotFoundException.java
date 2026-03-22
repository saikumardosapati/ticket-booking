package org.example.exception;

public class ContentCreatorNotFoundException extends RuntimeException {

    public ContentCreatorNotFoundException(final Long id) {
        super("Content creator not found with id: " + id);
    }
}