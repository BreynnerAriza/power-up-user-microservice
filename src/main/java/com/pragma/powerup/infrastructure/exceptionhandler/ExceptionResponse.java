package com.pragma.powerup.infrastructure.exceptionhandler;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.net.URI;

@Getter
public enum ExceptionResponse {

    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND, "Resource not found", "https://httpstatuses.com/404"),
    RESOURCE_ALREADY_EXISTS(HttpStatus.CONFLICT, "Resource already exists", "https://httpstatuses.com/409"),
    INVALID_DATA(HttpStatus.BAD_REQUEST, "Invalid data", "https://httpstatuses.com/400"),
    VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "Validation error", "https://httpstatuses.com/400"),
    MALFORMED_JSON(HttpStatus.BAD_REQUEST, "Malformed JSON", "https://httpstatuses.com/400");

    private final HttpStatus status;
    private final String title;
    private final String uri;

    ExceptionResponse(HttpStatus status, String title, String uri) {
        this.status = status;
        this.title = title;
        this.uri = uri;
    }

    public URI getTypeUri() {
        return URI.create(uri);
    }

}
