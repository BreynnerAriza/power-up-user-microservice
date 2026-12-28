package com.pragma.powerup.infrastructure.input.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pragma.powerup.application.dto.request.CreateOwnerRequestDto;
import com.pragma.powerup.application.dto.response.OwnerCreatedResponseDto;
import com.pragma.powerup.application.handler.IUserHandler;
import com.pragma.powerup.domain.constants.UserConstants;
import com.pragma.powerup.domain.exception.DomainErrorCode;
import com.pragma.powerup.domain.exception.InvalidDataException;
import com.pragma.powerup.domain.exception.ResourceNotFoundException;
import com.pragma.powerup.infrastructure.configuration.SecurityConfig;
import com.pragma.powerup.infrastructure.exceptionhandler.ExceptionResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.time.LocalDate;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserRestController.class)
@Import(SecurityConfig.class)
class UserRestControllerTest {

    private static final String CREATE_OWNER_URL = "/api/v1/user/owner";
    private static final String IS_OWNER_URL = "/api/v1/user/{id}/is-owner";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private IUserHandler userHandler;

    @Test
    @DisplayName("Should return 201 and created owner response when request is valid")
    void createOwner_ShouldReturn201_WhenRequestIsValid() throws Exception {
        CreateOwnerRequestDto requestDto = buildValidRequest();
        OwnerCreatedResponseDto responseDto = buildResponseDto();
        when(userHandler.createOwner(any(CreateOwnerRequestDto.class))).thenReturn(responseDto);

        ResultActions response = mockMvc.perform(post(CREATE_OWNER_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)));

        response.andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Juan"))
                .andExpect(jsonPath("$.lastname").value("Perez"))
                .andExpect(jsonPath("$.dni").value("1098765432"))
                .andExpect(jsonPath("$.phone").value("+573005698325"))
                .andExpect(jsonPath("$.birthDate").value("1995-05-20"))
                .andExpect(jsonPath("$.email").value("juan.perez@example.com"))
                .andExpect(jsonPath("$.password").doesNotExist());

        verify(userHandler).createOwner(any(CreateOwnerRequestDto.class));
    }

    @Test
    @DisplayName("Should return 400 and validation error details when request fields are invalid")
    void createOwner_ShouldReturn400_WhenRequestFieldsAreInvalid() throws Exception {
        CreateOwnerRequestDto invalidRequest = new CreateOwnerRequestDto(
                "",
                "Perez",
                "123ABC",
                "+5730056983251",
                LocalDate.of(1995, 5, 20),
                "invalid-email",
                ""
        );

        ResultActions response = mockMvc.perform(post(CREATE_OWNER_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidRequest)));

        response.andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.title").value(ExceptionResponse.VALIDATION_ERROR.getTitle()))
                .andExpect(jsonPath("$.type").value(ExceptionResponse.VALIDATION_ERROR.getUri()))
                .andExpect(jsonPath("$.detail").value(containsString(UserConstants.ErrorMessages.NAME_REQUIRED)))
                .andExpect(jsonPath("$.detail").value(containsString(UserConstants.ErrorMessages.DNI_INVALID_FORMAT)))
                .andExpect(jsonPath("$.detail").value(containsString(UserConstants.ErrorMessages.PHONE_INVALID_FORMAT)))
                .andExpect(jsonPath("$.detail").value(containsString(UserConstants.ErrorMessages.EMAIL_INVALID_FORMAT)))
                .andExpect(jsonPath("$.detail").value(containsString(UserConstants.ErrorMessages.PASSWORD_REQUIRED)))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.instance").value(CREATE_OWNER_URL));

        verifyNoInteractions(userHandler);
    }

    @Test
    @DisplayName("Should return 200 and true when user is an owner")
    void isOwner_ShouldReturn200AndTrue_WhenUserIsOwner() throws Exception {
        Long userId = 1L;
        when(userHandler.isOwner(userId)).thenReturn(true);

        ResultActions response = mockMvc.perform(get(IS_OWNER_URL, userId));

        response.andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().string("true"));

        verify(userHandler).isOwner(userId);
    }

    @Test
    @DisplayName("Should return 200 and false when user exists but is not an owner")
    void isOwner_ShouldReturn200AndFalse_WhenUserIsNotOwner() throws Exception {
        Long userId = 2L;
        when(userHandler.isOwner(userId)).thenReturn(false);

        ResultActions response = mockMvc.perform(get(IS_OWNER_URL, userId));

        response.andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().string("false"));

        verify(userHandler).isOwner(userId);
    }

    @Test
    @DisplayName("Should return 404 ProblemDetail when user does not exist")
    void isOwner_ShouldReturn404_WhenUserDoesNotExist() throws Exception {
        Long userId = 99L;
        String errorMessage = String.format(UserConstants.ErrorMessages.USER_NOT_FOUND, userId);
        when(userHandler.isOwner(userId))
                .thenThrow(new ResourceNotFoundException(DomainErrorCode.USER_NOT_FOUND, errorMessage));

        ResultActions response = mockMvc.perform(get(IS_OWNER_URL, userId));

        response.andExpect(status().isNotFound())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.title").value(ExceptionResponse.RESOURCE_NOT_FOUND.getTitle()))
                .andExpect(jsonPath("$.type").value(ExceptionResponse.RESOURCE_NOT_FOUND.getUri()))
                .andExpect(jsonPath("$.detail").value(errorMessage))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.instance").value("/api/v1/user/" + userId + "/is-owner"));

        verify(userHandler).isOwner(userId);
    }

    @Test
    @DisplayName("Should return 400 ProblemDetail when user id is invalid")
    void isOwner_ShouldReturn400_WhenUserIdIsInvalid() throws Exception {
        Long invalidUserId = 0L;
        when(userHandler.isOwner(invalidUserId))
                .thenThrow(new InvalidDataException(UserConstants.ErrorMessages.USER_ID_INVALID));

        ResultActions response = mockMvc.perform(get(IS_OWNER_URL, invalidUserId));

        response.andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.title").value(ExceptionResponse.INVALID_DATA.getTitle()))
                .andExpect(jsonPath("$.type").value(ExceptionResponse.INVALID_DATA.getUri()))
                .andExpect(jsonPath("$.detail").value(UserConstants.ErrorMessages.USER_ID_INVALID))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.instance").value("/api/v1/user/" + invalidUserId + "/is-owner"));

        verify(userHandler).isOwner(invalidUserId);
    }

    @Test
    @DisplayName("Should return 400 ProblemDetail when user id is not numeric")
    void isOwner_ShouldReturn400_WhenUserIdIsNotNumeric() throws Exception {
        ResultActions response = mockMvc.perform(get(IS_OWNER_URL, "abc"));

        response.andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.title").value(ExceptionResponse.INVALID_DATA.getTitle()))
                .andExpect(jsonPath("$.type").value(ExceptionResponse.INVALID_DATA.getUri()))
                .andExpect(jsonPath("$.detail").value("Parameter 'id' has an invalid type or format."))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.instance").value("/api/v1/user/abc/is-owner"));

        verifyNoInteractions(userHandler);
    }

    private CreateOwnerRequestDto buildValidRequest() {
        return new CreateOwnerRequestDto(
                "Juan",
                "Perez",
                "1098765432",
                "+573005698325",
                LocalDate.of(1995, 5, 20),
                "juan.perez@example.com",
                "Password123*"
        );
    }

    private OwnerCreatedResponseDto buildResponseDto() {
        return new OwnerCreatedResponseDto(
                1L,
                "Juan",
                "Perez",
                "1098765432",
                "+573005698325",
                LocalDate.of(1995, 5, 20),
                "juan.perez@example.com"
        );
    }

}
