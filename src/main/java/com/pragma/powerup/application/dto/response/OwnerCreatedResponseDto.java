package com.pragma.powerup.application.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.pragma.powerup.application.openapi.UserSchemaConstants;
import com.pragma.powerup.domain.constants.UserConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = UserSchemaConstants.SCHEMA_OWNER_CREATED_RESPONSE_DESCRIPTION)
public class OwnerCreatedResponseDto {

    @Schema(description = UserSchemaConstants.SCHEMA_ID_DESCRIPTION, example = UserSchemaConstants.SCHEMA_ID_EXAMPLE)
    private Long id;

    @Schema(description = UserSchemaConstants.SCHEMA_NAME_DESCRIPTION, example = UserSchemaConstants.SCHEMA_NAME_EXAMPLE)
    private String name;

    @Schema(description = UserSchemaConstants.SCHEMA_LASTNAME_DESCRIPTION, example = UserSchemaConstants.SCHEMA_LASTNAME_EXAMPLE)
    private String lastname;

    @Schema(description = UserSchemaConstants.SCHEMA_DNI_DESCRIPTION, example = UserSchemaConstants.SCHEMA_DNI_EXAMPLE)
    private String dni;

    @Schema(description = UserSchemaConstants.SCHEMA_PHONE_DESCRIPTION, example = UserSchemaConstants.SCHEMA_PHONE_EXAMPLE)
    private String phone;

    @JsonFormat(pattern = UserConstants.DATE_FORMAT)
    @Schema(description = UserSchemaConstants.SCHEMA_BIRTHDATE_DESCRIPTION, example = UserSchemaConstants.SCHEMA_BIRTHDATE_EXAMPLE, type = "string")
    private LocalDate birthDate;

    @Schema(description = UserSchemaConstants.SCHEMA_EMAIL_DESCRIPTION, example = UserSchemaConstants.SCHEMA_EMAIL_EXAMPLE)
    private String email;

}
