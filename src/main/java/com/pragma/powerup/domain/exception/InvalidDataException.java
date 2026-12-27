package com.pragma.powerup.domain.exception;

import java.util.List;

public class InvalidDataException extends RuntimeException {

    private final List<String> errors;

    public InvalidDataException(List<String> errors) {
        super(errors != null ? String.join(", ", errors) : "");
        this.errors = errors;
    }

    public InvalidDataException(String message) {
        super(message);
        this.errors = message != null ? List.of(message) : List.of();
    }

    public List<String> getErrors() {
        return errors;
    }

}


