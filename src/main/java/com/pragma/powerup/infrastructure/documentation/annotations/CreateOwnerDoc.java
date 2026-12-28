package com.pragma.powerup.infrastructure.documentation.annotations;

import com.pragma.powerup.application.dto.response.OwnerCreatedResponseDto;
import com.pragma.powerup.infrastructure.documentation.constants.ProblemDetailDocConstants;
import com.pragma.powerup.infrastructure.documentation.constants.UserControllerDocConstants;
import com.pragma.powerup.infrastructure.documentation.schema.ProblemDetailDoc;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Operation(summary = UserControllerDocConstants.CreateOwner.SUMMARY)
@ApiResponses(value = {
        @ApiResponse(
                responseCode = UserControllerDocConstants.Common.RESPONSE_201_CODE,
                description = UserControllerDocConstants.CreateOwner.RESPONSE_201_DESCRIPTION,
                content = @Content(
                        mediaType = ProblemDetailDocConstants.MEDIA_TYPE_JSON,
                        schema = @Schema(implementation = OwnerCreatedResponseDto.class)
                )
        ),
        @ApiResponse(
                responseCode = UserControllerDocConstants.Common.RESPONSE_400_CODE,
                description = UserControllerDocConstants.Common.RESPONSE_400_DESCRIPTION,
                content = @Content(
                        mediaType = ProblemDetailDocConstants.MEDIA_TYPE_PROBLEM_JSON,
                        schema = @Schema(implementation = ProblemDetailDoc.class)
                )
        ),
        @ApiResponse(
                responseCode = UserControllerDocConstants.Common.RESPONSE_404_CODE,
                description = UserControllerDocConstants.CreateOwner.RESPONSE_404_DESCRIPTION,
                content = @Content(
                        mediaType = ProblemDetailDocConstants.MEDIA_TYPE_PROBLEM_JSON,
                        schema = @Schema(implementation = ProblemDetailDoc.class)
                )
        ),
        @ApiResponse(
                responseCode = UserControllerDocConstants.Common.RESPONSE_409_CODE,
                description = UserControllerDocConstants.CreateOwner.RESPONSE_409_DESCRIPTION,
                content = @Content(
                        mediaType = ProblemDetailDocConstants.MEDIA_TYPE_PROBLEM_JSON,
                        schema = @Schema(implementation = ProblemDetailDoc.class)
                )
        )
})
public @interface CreateOwnerDoc {
}
