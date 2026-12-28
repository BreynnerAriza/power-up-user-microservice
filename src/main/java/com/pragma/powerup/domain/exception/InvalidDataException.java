package com.pragma.powerup.domain.exception;

import java.util.List;

public class InvalidDataException extends RuntimeException {

    private final DomainErrorCode code;
    private final List<String> errors;

    public InvalidDataException(List<String> errors) {
        this(DomainErrorCode.INVALID_USER_DATA, errors);
    }

    public InvalidDataException(String message) {
        this(DomainErrorCode.INVALID_USER_DATA, message);
    }

    public InvalidDataException(DomainErrorCode code, List<String> errors) {
        super(errors != null ? String.join(", ", errors) : "");
        this.code = code;
        this.errors = errors;
    }

    public InvalidDataException(DomainErrorCode code, String message) {
        super(message);
        this.code = code;
        this.errors = message != null ? List.of(message) : List.of();
    }

    public DomainErrorCode getCode() {
        return code;
    }

    public List<String> getErrors() {
        return errors;
    }

}
