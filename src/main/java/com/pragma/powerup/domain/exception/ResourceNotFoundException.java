package com.pragma.powerup.domain.exception;

public class ResourceNotFoundException extends RuntimeException {

    private final DomainErrorCode code;

    public ResourceNotFoundException(DomainErrorCode code, String message) {
        super(message);
        this.code = code;
    }

    public DomainErrorCode getCode() {
        return code;
    }

}
