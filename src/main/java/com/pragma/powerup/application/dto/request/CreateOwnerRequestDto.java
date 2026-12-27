package com.pragma.powerup.application.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.pragma.powerup.application.openapi.UserSchemaConstants;
import com.pragma.powerup.domain.constants.UserConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = UserSchemaConstants.SCHEMA_CREATE_OWNER_REQUEST_DESCRIPTION)
public class CreateOwnerRequestDto {

    @NotBlank(message = UserConstants.NAME_REQUIRED_MESSAGE)
    @Schema(description = UserSchemaConstants.SCHEMA_NAME_DESCRIPTION, example = UserSchemaConstants.SCHEMA_NAME_EXAMPLE)
    private String name;

    @NotBlank(message = UserConstants.LASTNAME_REQUIRED_MESSAGE)
    @Schema(description = UserSchemaConstants.SCHEMA_LASTNAME_DESCRIPTION, example = UserSchemaConstants.SCHEMA_LASTNAME_EXAMPLE)
    private String lastname;

    @NotBlank(message = UserConstants.DNI_REQUIRED_MESSAGE)
    @Pattern(regexp = UserConstants.DNI_REGEX, message = UserConstants.DNI_INVALID_FORMAT_MESSAGE)
    @Schema(description = UserSchemaConstants.SCHEMA_DNI_DESCRIPTION, example = UserSchemaConstants.SCHEMA_DNI_EXAMPLE)
    private String dni;

    @NotBlank(message = UserConstants.PHONE_REQUIRED_MESSAGE)
    @Pattern(regexp = UserConstants.PHONE_REGEX, message = UserConstants.PHONE_INVALID_FORMAT_MESSAGE)
    @Schema(description = UserSchemaConstants.SCHEMA_PHONE_DESCRIPTION, example = UserSchemaConstants.SCHEMA_PHONE_EXAMPLE)
    private String phone;

    @NotNull(message = UserConstants.BIRTHDATE_REQUIRED_MESSAGE)
    @JsonFormat(pattern = UserConstants.DATE_FORMAT)
    @Schema(description = UserSchemaConstants.SCHEMA_BIRTHDATE_DESCRIPTION, example = UserSchemaConstants.SCHEMA_BIRTHDATE_EXAMPLE, type = "string")
    private LocalDate birthDate;

    @NotBlank(message = UserConstants.EMAIL_REQUIRED_MESSAGE)
    @Pattern(regexp = UserConstants.EMAIL_REGEX, message = UserConstants.EMAIL_INVALID_FORMAT_MESSAGE)
    @Schema(description = UserSchemaConstants.SCHEMA_EMAIL_DESCRIPTION, example = UserSchemaConstants.SCHEMA_EMAIL_EXAMPLE)
    private String email;

    @NotBlank(message = UserConstants.PASSWORD_REQUIRED_MESSAGE)
    @Schema(description = UserSchemaConstants.SCHEMA_PASSWORD_DESCRIPTION, example = UserSchemaConstants.SCHEMA_PASSWORD_EXAMPLE)
    private String password;

}