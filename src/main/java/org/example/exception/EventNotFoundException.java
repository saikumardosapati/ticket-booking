package org.example.exception;

public class EventNotFoundException extends RuntimeException {

    public EventNotFoundException(final Long id) {
        super("Event not found with id: " + id);
    }
}