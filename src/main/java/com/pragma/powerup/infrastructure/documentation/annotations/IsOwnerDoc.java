package com.pragma.powerup.infrastructure.documentation.annotations;

import com.pragma.powerup.infrastructure.documentation.constants.ProblemDetailDocConstants;
import com.pragma.powerup.infrastructure.documentation.constants.UserControllerDocConstants;
import com.pragma.powerup.infrastructure.documentation.schema.ProblemDetailDoc;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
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
@Operation(
        summary = UserControllerDocConstants.IsOwner.SUMMARY,
        parameters = @Parameter(
                name = "id",
                in = ParameterIn.PATH,
                description = UserControllerDocConstants.Common.USER_ID_PARAM_DESCRIPTION,
                example = UserControllerDocConstants.Common.USER_ID_PARAM_EXAMPLE,
                required = true
        )
)
@ApiResponses(value = {
        @ApiResponse(
                responseCode = UserControllerDocConstants.Common.RESPONSE_200_CODE,
                description = UserControllerDocConstants.IsOwner.RESPONSE_200_DESCRIPTION,
                content = @Content(
                        mediaType = ProblemDetailDocConstants.MEDIA_TYPE_JSON,
                        schema = @Schema(implementation = Boolean.class)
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
                description = UserControllerDocConstants.IsOwner.RESPONSE_404_DESCRIPTION,
                content = @Content(
                        mediaType = ProblemDetailDocConstants.MEDIA_TYPE_PROBLEM_JSON,
                        schema = @Schema(implementation = ProblemDetailDoc.class)
                )
        )
})
public @interface IsOwnerDoc {
}
