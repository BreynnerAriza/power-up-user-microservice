package com.pragma.powerup.domain.exception;

public class ResourceAlreadyExistsException extends RuntimeException {

    private final DomainErrorCode code;

    public ResourceAlreadyExistsException(DomainErrorCode code, String message) {
        super(message);
        this.code = code;
    }

    public DomainErrorCode getCode() {
        return code;
    }

}
