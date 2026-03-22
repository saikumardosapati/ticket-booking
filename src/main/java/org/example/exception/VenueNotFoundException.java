package org.example.exception;

public class VenueNotFoundException extends RuntimeException {

    public VenueNotFoundException(final Long id) {
        super("Venue not found with id: " + id);
    }
}