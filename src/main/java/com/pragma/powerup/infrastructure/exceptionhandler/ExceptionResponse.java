package com.pragma.powerup.infrastructure.exceptionhandler;

import java.net.URI;

public enum ExceptionResponse {

    RESOURCE_NOT_FOUND("Resource not found", "https://httpstatuses.com/404"),
    RESOURCE_ALREADY_EXISTS("Resource already exists", "https://httpstatuses.com/409"),
    INVALID_DATA("Invalid data", "https://httpstatuses.com/400"),
    VALIDATION_ERROR("Validation error", "https://httpstatuses.com/400"),
    MALFORMED_JSON("Malformed JSON", "https://httpstatuses.com/400");

    private final String title;
    private final String uri;

    ExceptionResponse(String title, String uri) {
        this.title = title;
        this.uri = uri;
    }

    public String getTitle() {
        return title;
    }

    public String getUri() {
        return uri;
    }

    public URI getTypeUri() {
        return URI.create(uri);
    }

}