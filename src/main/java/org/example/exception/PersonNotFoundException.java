package org.example.exception;

public class PersonNotFoundException extends RuntimeException {

    public PersonNotFoundException(final Long id) {
        super("Person not found with id: " + id);
    }
}