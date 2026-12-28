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
@Schema(description = UserSchemaConstants.Dtos.OWNER_CREATED_RESPONSE_DESCRIPTION)
public class OwnerCreatedResponseDto {

    @Schema(description = UserSchemaConstants.Fields.ID_DESCRIPTION, example = UserSchemaConstants.Fields.ID_EXAMPLE)
    private Long id;

    @Schema(description = UserSchemaConstants.Fields.NAME_DESCRIPTION, example = UserSchemaConstants.Fields.NAME_EXAMPLE)
    private String name;

    @Schema(description = UserSchemaConstants.Fields.LASTNAME_DESCRIPTION, example = UserSchemaConstants.Fields.LASTNAME_EXAMPLE)
    private String lastname;

    @Schema(description = UserSchemaConstants.Fields.DNI_DESCRIPTION, example = UserSchemaConstants.Fields.DNI_EXAMPLE)
    private String dni;

    @Schema(description = UserSchemaConstants.Fields.PHONE_DESCRIPTION, example = UserSchemaConstants.Fields.PHONE_EXAMPLE)
    private String phone;

    @JsonFormat(pattern = UserConstants.Rules.DATE_FORMAT)
    @Schema(description = UserSchemaConstants.Fields.BIRTHDATE_DESCRIPTION, example = UserSchemaConstants.Fields.BIRTHDATE_EXAMPLE, type = "string")
    private LocalDate birthDate;

    @Schema(description = UserSchemaConstants.Fields.EMAIL_DESCRIPTION, example = UserSchemaConstants.Fields.EMAIL_EXAMPLE)
    private String email;

}
