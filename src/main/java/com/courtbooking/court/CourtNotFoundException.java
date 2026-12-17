package com.courtbooking.court;

public class CourtNotFoundException extends RuntimeException {

    public CourtNotFoundException(Long id) {
        super("Court not found: " + id);
    }
}
