package com.pragma.powerup.domain.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InvalidDataExceptionTest {

    @Test
    @DisplayName("Should join errors into message and expose list when errors list is provided")
    void constructor_ShouldJoinErrorsAndStoreList_WhenErrorsListIsProvided() {
        List<String> errors = List.of("Name is required.", "Email is required.");

        InvalidDataException exception = new InvalidDataException(errors);

        assertEquals("Name is required., Email is required.", exception.getMessage());
        assertEquals(errors, exception.getErrors());
    }

    @Test
    @DisplayName("Should use empty message and null errors list when errors list is null")
    void constructor_ShouldUseEmptyMessageAndNullErrors_WhenErrorsListIsNull() {
        List<String> errors = null;

        InvalidDataException exception = new InvalidDataException(errors);

        assertEquals("", exception.getMessage());
        assertNull(exception.getErrors());
    }

    @Test
    @DisplayName("Should set message and single-element errors list when message is provided")
    void constructor_ShouldSetMessageAndSingletonList_WhenMessageIsProvided() {
        String message = "User data is required.";

        InvalidDataException exception = new InvalidDataException(message);

        assertEquals(message, exception.getMessage());
        assertEquals(List.of(message), exception.getErrors());
    }

    @Test
    @DisplayName("Should set null message and empty errors list when message is null")
    void constructor_ShouldUseNullMessageAndEmptyList_WhenMessageIsNull() {
        String message = null;

        InvalidDataException exception = new InvalidDataException(message);

        assertNull(exception.getMessage());
        assertTrue(exception.getErrors().isEmpty());
    }

}
