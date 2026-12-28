package com.pragma.powerup.domain.validator;

import com.pragma.powerup.domain.constants.UserConstants;
import com.pragma.powerup.domain.exception.InvalidDataException;
import com.pragma.powerup.domain.model.UserModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserValidatorTest {

    @Test
    @DisplayName("Should pass validation when all new user fields are valid and user is an adult midpoint age")
    void validateNewUser_ShouldNotThrow_WhenUserIsValid() {
        UserModel user = buildValidUser();
        user.setBirthDate(LocalDate.now().minusYears(30));

        assertDoesNotThrow(() -> UserValidator.validateNewUser(user));
    }

    @ParameterizedTest
    @ValueSource(strings = {"1", "1098765432"})
    @DisplayName("Should pass validation when DNI matches minimum and typical valid boundaries")
    void validateNewUser_ShouldNotThrow_WhenDniIsValidBoundary(String dni) {
        UserModel user = buildValidUser();
        user.setDni(dni);

        assertDoesNotThrow(() -> UserValidator.validateNewUser(user));
    }

    @ParameterizedTest
    @ValueSource(strings = {"+1", "+573005698", "+573005698325", "1", "3005698325", "5730056983251"})
    @DisplayName("Should pass validation when phone matches minimum, midpoint, and maximum valid boundaries")
    void validateNewUser_ShouldNotThrow_WhenPhoneIsValidBoundary(String phone) {
        UserModel user = buildValidUser();
        user.setPhone(phone);

        assertDoesNotThrow(() -> UserValidator.validateNewUser(user));
    }

    @Test
    @DisplayName("Should pass validation when user is exactly 18 years old today")
    void validateNewUser_ShouldNotThrow_WhenUserIsExactly18YearsOld() {
        UserModel user = buildValidUser();
        user.setBirthDate(LocalDate.now().minusYears(UserConstants.Rules.AGE_ADULT));

        assertDoesNotThrow(() -> UserValidator.validateNewUser(user));
    }

    @ParameterizedTest
    @ValueSource(strings = {"a@b.co", "juan.perez@example.com", "user.name+tag_1@sub-domain.org"})
    @DisplayName("Should pass validation when email matches minimum and typical valid boundaries")
    void validateNewUser_ShouldNotThrow_WhenEmailIsValidBoundary(String email) {
        UserModel user = buildValidUser();
        user.setEmail(email);

        assertDoesNotThrow(() -> UserValidator.validateNewUser(user));
    }

    @Test
    @DisplayName("Should throw InvalidDataException when user is null")
    void validateNewUser_ShouldThrowException_WhenUserIsNull() {
        UserModel user = null;

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.USER_DATA_REQUIRED));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    @DisplayName("Should throw InvalidDataException when name is null, empty, or blank")
    void validateNewUser_ShouldThrowException_WhenNameIsNullOrBlank(String name) {
        UserModel user = buildValidUser();
        user.setName(name);

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.NAME_REQUIRED));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    @DisplayName("Should throw InvalidDataException when lastname is null, empty, or blank")
    void validateNewUser_ShouldThrowException_WhenLastnameIsNullOrBlank(String lastname) {
        UserModel user = buildValidUser();
        user.setLastname(lastname);

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.LASTNAME_REQUIRED));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    @DisplayName("Should throw InvalidDataException when DNI is null, empty, or blank")
    void validateNewUser_ShouldThrowException_WhenDniIsNullOrBlank(String dni) {
        UserModel user = buildValidUser();
        user.setDni(dni);

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.DNI_REQUIRED));
    }

    @ParameterizedTest
    @ValueSource(strings = {"123ABC", "12-34", "12.34", "123 456"})
    @DisplayName("Should throw InvalidDataException when DNI has invalid format")
    void validateNewUser_ShouldThrowException_WhenDniHasInvalidFormat(String dni) {
        UserModel user = buildValidUser();
        user.setDni(dni);

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.DNI_INVALID_FORMAT));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    @DisplayName("Should throw InvalidDataException when phone is null, empty, or blank")
    void validateNewUser_ShouldThrowException_WhenPhoneIsNullOrBlank(String phone) {
        UserModel user = buildValidUser();
        user.setPhone(phone);

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.PHONE_REQUIRED));
    }

    @ParameterizedTest
    @ValueSource(strings = {"+", "+5730056983251", "12345678901234", "300-569-8325", "300abc", "57+3005698325"})
    @DisplayName("Should throw InvalidDataException when phone has invalid format")
    void validateNewUser_ShouldThrowException_WhenPhoneHasInvalidFormat(String phone) {
        UserModel user = buildValidUser();
        user.setPhone(phone);

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.PHONE_INVALID_FORMAT));
    }

    @Test
    @DisplayName("Should throw InvalidDataException when birth date is null")
    void validateNewUser_ShouldThrowException_WhenBirthDateIsNull() {
        UserModel user = buildValidUser();
        user.setBirthDate(null);

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.BIRTHDATE_REQUIRED));
    }

    @Test
    @DisplayName("Should throw InvalidDataException when birth date is in the future")
    void validateNewUser_ShouldThrowException_WhenBirthDateIsFuture() {
        UserModel user = buildValidUser();
        user.setBirthDate(LocalDate.now().plusDays(1));

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.BIRTHDATE_FUTURE));
    }

    @Test
    @DisplayName("Should throw InvalidDataException when birth date is today")
    void validateNewUser_ShouldThrowException_WhenBirthDateIsToday() {
        UserModel user = buildValidUser();
        user.setBirthDate(LocalDate.now());

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.USER_UNDERAGE));
    }

    @Test
    @DisplayName("Should throw InvalidDataException when user is underage")
    void validateNewUser_ShouldThrowException_WhenUserIsUnderage() {
        UserModel user = buildValidUser();
        user.setBirthDate(LocalDate.now().minusYears(UserConstants.Rules.AGE_ADULT).plusDays(1));

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.USER_UNDERAGE));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    @DisplayName("Should throw InvalidDataException when email is null, empty, or blank")
    void validateNewUser_ShouldThrowException_WhenEmailIsNullOrBlank(String email) {
        UserModel user = buildValidUser();
        user.setEmail(email);

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.EMAIL_REQUIRED));
    }

    @ParameterizedTest
    @ValueSource(strings = {"invalid-email", "user@", "@domain.com", "user@domain", "user@domain.c", "user name@domain.com"})
    @DisplayName("Should throw InvalidDataException when email has invalid format")
    void validateNewUser_ShouldThrowException_WhenEmailHasInvalidFormat(String email) {
        UserModel user = buildValidUser();
        user.setEmail(email);

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.EMAIL_INVALID_FORMAT));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    @DisplayName("Should throw InvalidDataException when password is null, empty, or blank")
    void validateNewUser_ShouldThrowException_WhenPasswordIsNullOrBlank(String password) {
        UserModel user = buildValidUser();
        user.setPassword(password);

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.PASSWORD_REQUIRED));
    }

    @Test
    @DisplayName("Should collect all validation errors when all required fields are missing")
    void validateNewUser_ShouldCollectAllErrors_WhenAllFieldsAreMissing() {
        UserModel user = new UserModel();

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> UserValidator.validateNewUser(user)
        );

        assertEquals(7, exception.getErrors().size());
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.NAME_REQUIRED));
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.LASTNAME_REQUIRED));
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.DNI_REQUIRED));
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.PHONE_REQUIRED));
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.BIRTHDATE_REQUIRED));
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.EMAIL_REQUIRED));
        assertTrue(exception.getErrors().contains(UserConstants.ErrorMessages.PASSWORD_REQUIRED));
    }

    private UserModel buildValidUser() {
        UserModel user = new UserModel();
        user.setName("Juan");
        user.setLastname("Perez");
        user.setDni("1098765432");
        user.setPhone("+573005698325");
        user.setBirthDate(LocalDate.of(1995, 5, 20));
        user.setEmail("juan.perez@example.com");
        user.setPassword("Password123*");
        return user;
    }

}
