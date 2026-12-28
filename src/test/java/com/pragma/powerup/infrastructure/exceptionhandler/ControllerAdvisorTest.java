package com.pragma.powerup.infrastructure.exceptionhandler;

import com.pragma.powerup.domain.constants.RoleConstants;
import com.pragma.powerup.domain.constants.UserConstants;
import com.pragma.powerup.domain.exception.DomainErrorCode;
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
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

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
        ResourceNotFoundException exception = new ResourceNotFoundException(DomainErrorCode.ROLE_NOT_FOUND, message);

        ResponseEntity<ProblemDetail> response = controllerAdvisor.handleResourceNotFoundException(exception);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.NOT_FOUND.value(), response.getBody().getStatus());
        assertEquals(ExceptionResponse.RESOURCE_NOT_FOUND.getTitle(), response.getBody().getTitle());
        assertEquals(ExceptionResponse.RESOURCE_NOT_FOUND.getTypeUri(), response.getBody().getType());
        assertEquals(message, response.getBody().getDetail());
        assertNotNull(response.getBody().getProperties());
        assertEquals(DomainErrorCode.ROLE_NOT_FOUND.name(), response.getBody().getProperties().get("code"));
        assertNotNull(response.getBody().getProperties().get("timestamp"));
    }

    @Test
    @DisplayName("Should return 409 problem detail when ResourceAlreadyExistsException is thrown")
    void handleResourceAlreadyExistsException_ShouldReturn409_WhenExceptionIsThrown() {
        String message = String.format(UserConstants.ErrorMessages.EMAIL_ALREADY_EXISTS, "juan.perez@example.com");
        ResourceAlreadyExistsException exception = new ResourceAlreadyExistsException(DomainErrorCode.EMAIL_ALREADY_EXISTS, message);

        ResponseEntity<ProblemDetail> response = controllerAdvisor.handleResourceAlreadyExistsException(exception);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.CONFLICT.value(), response.getBody().getStatus());
        assertEquals(ExceptionResponse.RESOURCE_ALREADY_EXISTS.getTitle(), response.getBody().getTitle());
        assertEquals(ExceptionResponse.RESOURCE_ALREADY_EXISTS.getTypeUri(), response.getBody().getType());
        assertEquals(message, response.getBody().getDetail());
        assertNotNull(response.getBody().getProperties());
        assertEquals(DomainErrorCode.EMAIL_ALREADY_EXISTS.name(), response.getBody().getProperties().get("code"));
        assertNotNull(response.getBody().getProperties().get("timestamp"));
    }

    @Test
    @DisplayName("Should return 400 problem detail when InvalidDataException is thrown")
    void handleInvalidDataException_ShouldReturn400_WhenExceptionIsThrown() {
        InvalidDataException exception = new InvalidDataException(UserConstants.ErrorMessages.USER_UNDERAGE);

        ResponseEntity<ProblemDetail> response = controllerAdvisor.handleInvalidDataException(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.BAD_REQUEST.value(), response.getBody().getStatus());
        assertEquals(ExceptionResponse.INVALID_DATA.getTitle(), response.getBody().getTitle());
        assertEquals(ExceptionResponse.INVALID_DATA.getTypeUri(), response.getBody().getType());
        assertEquals(UserConstants.ErrorMessages.USER_UNDERAGE, response.getBody().getDetail());
        assertNotNull(response.getBody().getProperties());
        assertEquals(DomainErrorCode.INVALID_USER_DATA.name(), response.getBody().getProperties().get("code"));
        assertNotNull(response.getBody().getProperties().get("timestamp"));
    }

    @Test
    @DisplayName("Should return 400 problem detail with joined field errors when MethodArgumentNotValidException is thrown")
    void handleMethodArgumentNotValidException_ShouldReturn400_WhenFieldErrorsExist() {
        BindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "createOwnerRequestDto");
        bindingResult.addError(new FieldError("createOwnerRequestDto", "name", UserConstants.ErrorMessages.NAME_REQUIRED));
        bindingResult.addError(new FieldError("createOwnerRequestDto", "email", UserConstants.ErrorMessages.EMAIL_INVALID_FORMAT));
        MethodArgumentNotValidException exception = mock(MethodArgumentNotValidException.class);
        when(exception.getBindingResult()).thenReturn(bindingResult);

        ResponseEntity<ProblemDetail> response = controllerAdvisor.handleMethodArgumentNotValidException(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.BAD_REQUEST.value(), response.getBody().getStatus());
        assertEquals(ExceptionResponse.VALIDATION_ERROR.getTitle(), response.getBody().getTitle());
        assertEquals(ExceptionResponse.VALIDATION_ERROR.getTypeUri(), response.getBody().getType());
        assertEquals(
                UserConstants.ErrorMessages.NAME_REQUIRED + ", " + UserConstants.ErrorMessages.EMAIL_INVALID_FORMAT,
                response.getBody().getDetail()
        );
        assertNotNull(response.getBody().getProperties());
        assertEquals(ExceptionResponse.VALIDATION_ERROR.name(), response.getBody().getProperties().get("code"));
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
        assertEquals(ExceptionResponse.MALFORMED_JSON.name(), response.getBody().getProperties().get("code"));
        assertNotNull(response.getBody().getProperties().get("timestamp"));
    }

    @Test
    @DisplayName("Should return 400 problem detail when MethodArgumentTypeMismatchException is thrown")
    void handleMethodArgumentTypeMismatchException_ShouldReturn400_WhenParameterTypeIsInvalid() {
        MethodArgumentTypeMismatchException exception = mock(MethodArgumentTypeMismatchException.class);
        when(exception.getName()).thenReturn("id");

        ResponseEntity<ProblemDetail> response = controllerAdvisor.handleMethodArgumentTypeMismatchException(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.BAD_REQUEST.value(), response.getBody().getStatus());
        assertEquals(ExceptionResponse.INVALID_DATA.getTitle(), response.getBody().getTitle());
        assertEquals(ExceptionResponse.INVALID_DATA.getTypeUri(), response.getBody().getType());
        assertEquals("Parameter 'id' has an invalid type or format.", response.getBody().getDetail());
        assertNotNull(response.getBody().getProperties());
        assertEquals(ExceptionResponse.INVALID_DATA.name(), response.getBody().getProperties().get("code"));
        assertNotNull(response.getBody().getProperties().get("timestamp"));
    }

}
