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
@Schema(description = UserSchemaConstants.Dtos.CREATE_OWNER_REQUEST_DESCRIPTION)
public class CreateOwnerRequestDto {

    @NotBlank(message = UserConstants.ErrorMessages.NAME_REQUIRED)
    @Schema(description = UserSchemaConstants.Fields.NAME_DESCRIPTION, example = UserSchemaConstants.Fields.NAME_EXAMPLE)
    private String name;

    @NotBlank(message = UserConstants.ErrorMessages.LASTNAME_REQUIRED)
    @Schema(description = UserSchemaConstants.Fields.LASTNAME_DESCRIPTION, example = UserSchemaConstants.Fields.LASTNAME_EXAMPLE)
    private String lastname;

    @NotBlank(message = UserConstants.ErrorMessages.DNI_REQUIRED)
    @Pattern(regexp = UserConstants.Rules.DNI_REGEX, message = UserConstants.ErrorMessages.DNI_INVALID_FORMAT)
    @Schema(description = UserSchemaConstants.Fields.DNI_DESCRIPTION, example = UserSchemaConstants.Fields.DNI_EXAMPLE)
    private String dni;

    @NotBlank(message = UserConstants.ErrorMessages.PHONE_REQUIRED)
    @Pattern(regexp = UserConstants.Rules.PHONE_REGEX, message = UserConstants.ErrorMessages.PHONE_INVALID_FORMAT)
    @Schema(description = UserSchemaConstants.Fields.PHONE_DESCRIPTION, example = UserSchemaConstants.Fields.PHONE_EXAMPLE)
    private String phone;

    @NotNull(message = UserConstants.ErrorMessages.BIRTHDATE_REQUIRED)
    @JsonFormat(pattern = UserConstants.Rules.DATE_FORMAT)
    @Schema(description = UserSchemaConstants.Fields.BIRTHDATE_DESCRIPTION, example = UserSchemaConstants.Fields.BIRTHDATE_EXAMPLE, type = "string")
    private LocalDate birthDate;

    @NotBlank(message = UserConstants.ErrorMessages.EMAIL_REQUIRED)
    @Pattern(regexp = UserConstants.Rules.EMAIL_REGEX, message = UserConstants.ErrorMessages.EMAIL_INVALID_FORMAT)
    @Schema(description = UserSchemaConstants.Fields.EMAIL_DESCRIPTION, example = UserSchemaConstants.Fields.EMAIL_EXAMPLE)
    private String email;

    @NotBlank(message = UserConstants.ErrorMessages.PASSWORD_REQUIRED)
    @Schema(description = UserSchemaConstants.Fields.PASSWORD_DESCRIPTION, example = UserSchemaConstants.Fields.PASSWORD_EXAMPLE)
    private String password;

}