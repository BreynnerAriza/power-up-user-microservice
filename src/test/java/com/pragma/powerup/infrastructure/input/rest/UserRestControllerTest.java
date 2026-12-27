package com.pragma.powerup.infrastructure.input.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pragma.powerup.application.dto.request.CreateOwnerRequestDto;
import com.pragma.powerup.application.dto.response.OwnerCreatedResponseDto;
import com.pragma.powerup.application.handler.IUserHandler;
import com.pragma.powerup.domain.constants.UserConstants;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserRestController.class)
@Import(SecurityConfig.class)
class UserRestControllerTest {

    private static final String CREATE_OWNER_URL = "/api/v1/user/owner";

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
                .andExpect(jsonPath("$.detail").value(containsString(UserConstants.NAME_REQUIRED_MESSAGE)))
                .andExpect(jsonPath("$.detail").value(containsString(UserConstants.DNI_INVALID_FORMAT_MESSAGE)))
                .andExpect(jsonPath("$.detail").value(containsString(UserConstants.PHONE_INVALID_FORMAT_MESSAGE)))
                .andExpect(jsonPath("$.detail").value(containsString(UserConstants.EMAIL_INVALID_FORMAT_MESSAGE)))
                .andExpect(jsonPath("$.detail").value(containsString(UserConstants.PASSWORD_REQUIRED_MESSAGE)))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.instance").value(CREATE_OWNER_URL));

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
