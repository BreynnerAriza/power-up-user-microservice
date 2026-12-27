package com.pragma.powerup.infrastructure.documentation.constants;

public final class ProblemDetailDocConstants {

    private ProblemDetailDocConstants() {
        throw new IllegalStateException("Utility / Documentation constants class");
    }

    public static final String MEDIA_TYPE_JSON = "application/json";
    public static final String MEDIA_TYPE_PROBLEM_JSON = "application/problem+json";

    public static final String SCHEMA_PROBLEM_DETAIL_DESCRIPTION = "Standard error response body based on RFC 7807 Problem Details";

    public static final String SCHEMA_ERROR_TYPE_DESCRIPTION = "URI reference that identifies the error type";
    public static final String SCHEMA_ERROR_TYPE_EXAMPLE = "https://httpstatuses.com/400";

    public static final String SCHEMA_ERROR_TITLE_DESCRIPTION = "Short, human-readable summary of the error";
    public static final String SCHEMA_ERROR_TITLE_EXAMPLE = "Validation error";

    public static final String SCHEMA_ERROR_STATUS_DESCRIPTION = "HTTP status code";
    public static final String SCHEMA_ERROR_STATUS_EXAMPLE = "400";

    public static final String SCHEMA_ERROR_DETAIL_DESCRIPTION = "Detailed explanation of the error";
    public static final String SCHEMA_ERROR_DETAIL_EXAMPLE = "Name is required., Email format is not valid.";

    public static final String SCHEMA_ERROR_INSTANCE_DESCRIPTION = "URI reference of the request path that triggered the error";
    public static final String SCHEMA_ERROR_INSTANCE_EXAMPLE = "/api/v1/user/owner";

    public static final String SCHEMA_ERROR_TIMESTAMP_DESCRIPTION = "UTC timestamp when the error occurred";
    public static final String SCHEMA_ERROR_TIMESTAMP_EXAMPLE = "2026-12-27T20:41:13.123Z";

}
