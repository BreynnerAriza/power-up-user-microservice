package com.pragma.powerup.infrastructure.documentation.schema;

import com.pragma.powerup.infrastructure.documentation.constants.ProblemDetailDocConstants;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

import java.net.URI;
import java.time.Instant;

@Getter
@Schema(name = "ProblemDetail", description = ProblemDetailDocConstants.SCHEMA_PROBLEM_DETAIL_DESCRIPTION)
public class ProblemDetailDoc {

    @Schema(description = ProblemDetailDocConstants.SCHEMA_ERROR_TYPE_DESCRIPTION, example = ProblemDetailDocConstants.SCHEMA_ERROR_TYPE_EXAMPLE)
    private URI type;

    @Schema(description = ProblemDetailDocConstants.SCHEMA_ERROR_TITLE_DESCRIPTION, example = ProblemDetailDocConstants.SCHEMA_ERROR_TITLE_EXAMPLE)
    private String title;

    @Schema(description = ProblemDetailDocConstants.SCHEMA_ERROR_STATUS_DESCRIPTION, example = ProblemDetailDocConstants.SCHEMA_ERROR_STATUS_EXAMPLE)
    private int status;

    @Schema(description = ProblemDetailDocConstants.SCHEMA_ERROR_DETAIL_DESCRIPTION, example = ProblemDetailDocConstants.SCHEMA_ERROR_DETAIL_EXAMPLE)
    private String detail;

    @Schema(description = ProblemDetailDocConstants.SCHEMA_ERROR_INSTANCE_DESCRIPTION, example = ProblemDetailDocConstants.SCHEMA_ERROR_INSTANCE_EXAMPLE)
    private URI instance;

    @Schema(description = ProblemDetailDocConstants.SCHEMA_ERROR_TIMESTAMP_DESCRIPTION, example = ProblemDetailDocConstants.SCHEMA_ERROR_TIMESTAMP_EXAMPLE)
    private Instant timestamp;

}
