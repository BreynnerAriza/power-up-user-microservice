package com.pragma.powerup.infrastructure.exceptionhandler;

import com.pragma.powerup.domain.constants.RoleConstants;
import com.pragma.powerup.domain.constants.UserConstants;
import com.pragma.powerup.domain.exception.InvalidDataException;
import com.pragma.powerup.domain.exception.ResourceAlreadyExistsException;
import com.pragma.powerup.domain.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ControllerAdvisorTest {

    private ControllerAdvisor controllerAdvisor;

    @BeforeEach
    void setUp() {
        controllerAdvisor = new ControllerAdvisor();
    }

    @Test
    @DisplayName("Should return 404 problem detail when ResourceNotFoundException is thrown")
    void handleResourceNotFoundException_ShouldReturn404_WhenExceptionIsThrown() {
        String message = String.format(RoleConstants.ROLE_NOT_FOUND_MESSAGE, RoleConstants.ROLE_OWNER);
        ResourceNotFoundException exception = new ResourceNotFoundException(message);

        ResponseEntity<ProblemDetail> response = controllerAdvisor.handleResourceNotFoundException(exception);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.NOT_FOUND.value(), response.getBody().getStatus());
        assertEquals(ExceptionResponse.RESOURCE_NOT_FOUND.getTitle(), response.getBody().getTitle());
        assertEquals(ExceptionResponse.RESOURCE_NOT_FOUND.getTypeUri(), response.getBody().getType());
        assertEquals(message, response.getBody().getDetail());
        assertNotNull(response.getBody().getProperties());
        assertNotNull(response.getBody().getProperties().get("timestamp"));
    }

    @Test
    @DisplayName("Should return 409 problem detail when ResourceAlreadyExistsException is thrown")
    void handleResourceAlreadyExistsException_ShouldReturn409_WhenExceptionIsThrown() {
        String message = String.format(UserConstants.EMAIL_ALREADY_EXISTS_MESSAGE, "juan.perez@example.com");
        ResourceAlreadyExistsException exception = new ResourceAlreadyExistsException(message);

        ResponseEntity<ProblemDetail> response = controllerAdvisor.handleResourceAlreadyExistsException(exception);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.CONFLICT.value(), response.getBody().getStatus());
        assertEquals(ExceptionResponse.RESOURCE_ALREADY_EXISTS.getTitle(), response.getBody().getTitle());
        assertEquals(ExceptionResponse.RESOURCE_ALREADY_EXISTS.getTypeUri(), response.getBody().getType());
        assertEquals(message, response.getBody().getDetail());
        assertNotNull(response.getBody().getProperties());
        assertNotNull(response.getBody().getProperties().get("timestamp"));
    }

    @Test
    @DisplayName("Should return 400 problem detail when InvalidDataException is thrown")
    void handleInvalidDataException_ShouldReturn400_WhenExceptionIsThrown() {
        InvalidDataException exception = new InvalidDataException(UserConstants.USER_UNDERAGE_MESSAGE);

        ResponseEntity<ProblemDetail> response = controllerAdvisor.handleInvalidDataException(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.BAD_REQUEST.value(), response.getBody().getStatus());
        assertEquals(ExceptionResponse.INVALID_DATA.getTitle(), response.getBody().getTitle());
        assertEquals(ExceptionResponse.INVALID_DATA.getTypeUri(), response.getBody().getType());
        assertEquals(UserConstants.USER_UNDERAGE_MESSAGE, response.getBody().getDetail());
        assertNotNull(response.getBody().getProperties());
        assertNotNull(response.getBody().getProperties().get("timestamp"));
    }

    @Test
    @DisplayName("Should return 400 problem detail with joined field errors when MethodArgumentNotValidException is thrown")
    void handleMethodArgumentNotValidException_ShouldReturn400_WhenFieldErrorsExist() {
        BindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "createOwnerRequestDto");
        bindingResult.addError(new FieldError("createOwnerRequestDto", "name", UserConstants.NAME_REQUIRED_MESSAGE));
        bindingResult.addError(new FieldError("createOwnerRequestDto", "email", UserConstants.EMAIL_INVALID_FORMAT_MESSAGE));
        MethodArgumentNotValidException exception = mock(MethodArgumentNotValidException.class);
        when(exception.getBindingResult()).thenReturn(bindingResult);

        ResponseEntity<ProblemDetail> response = controllerAdvisor.handleMethodArgumentNotValidException(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.BAD_REQUEST.value(), response.getBody().getStatus());
        assertEquals(ExceptionResponse.VALIDATION_ERROR.getTitle(), response.getBody().getTitle());
        assertEquals(ExceptionResponse.VALIDATION_ERROR.getTypeUri(), response.getBody().getType());
        assertEquals(
                UserConstants.NAME_REQUIRED_MESSAGE + ", " + UserConstants.EMAIL_INVALID_FORMAT_MESSAGE,
                response.getBody().getDetail()
        );
        assertNotNull(response.getBody().getProperties());
        assertNotNull(response.getBody().getProperties().get("timestamp"));
    }

    @Test
    @DisplayName("Should return 400 problem detail when HttpMessageNotReadableException is thrown")
    void handleHttpMessageNotReadableException_ShouldReturn400_WhenJsonIsMalformed() {
        HttpMessageNotReadableException exception = mock(HttpMessageNotReadableException.class);

        ResponseEntity<ProblemDetail> response = controllerAdvisor.handleHttpMessageNotReadableException(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.BAD_REQUEST.value(), response.getBody().getStatus());
        assertEquals(ExceptionResponse.MALFORMED_JSON.getTitle(), response.getBody().getTitle());
        assertEquals(ExceptionResponse.MALFORMED_JSON.getTypeUri(), response.getBody().getType());
        assertEquals(
                "The request body is invalid or does not have a properly structured JSON format.",
                response.getBody().getDetail()
        );
        assertNotNull(response.getBody().getProperties());
        assertNotNull(response.getBody().getProperties().get("timestamp"));
    }

}
