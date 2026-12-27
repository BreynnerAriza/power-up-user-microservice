package com.pragma.powerup.domain.validator;

import com.pragma.powerup.domain.constants.UserConstants;
import com.pragma.powerup.domain.exception.InvalidDataException;
import com.pragma.powerup.domain.model.UserModel;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class UserValidator {

    private UserValidator() {
        throw new IllegalStateException("Utility / Validator class");
    }

    public static void validateNewUser(UserModel user) {
        if (user == null) {
            throw new InvalidDataException(UserConstants.USER_DATA_REQUIRED_MESSAGE);
        }

        List<String> errors = new ArrayList<>();

        validateName(user.getName(), errors);
        validateLastname(user.getLastname(), errors);
        validateDni(user.getDni(), errors);
        validatePhone(user.getPhone(), errors);
        validateBirthDate(user.getBirthDate(), errors);
        validateEmail(user.getEmail(), errors);
        validatePassword(user.getPassword(), errors);

        if (!errors.isEmpty()) {
            throw new InvalidDataException(errors);
        }
    }

    private static void validateName(String name, List<String> errors) {
        if (isNullOrBlank(name)) {
            errors.add(UserConstants.NAME_REQUIRED_MESSAGE);
        }
    }

    private static void validateLastname(String lastname, List<String> errors) {
        if (isNullOrBlank(lastname)) {
            errors.add(UserConstants.LASTNAME_REQUIRED_MESSAGE);
        }
    }

    private static void validateDni(String dni, List<String> errors) {
        if (isNullOrBlank(dni)) {
            errors.add(UserConstants.DNI_REQUIRED_MESSAGE);
        } else if (!dni.matches(UserConstants.DNI_REGEX)) {
            errors.add(UserConstants.DNI_INVALID_FORMAT_MESSAGE);
        }
    }

    private static void validatePhone(String phone, List<String> errors) {
        if (isNullOrBlank(phone)) {
            errors.add(UserConstants.PHONE_REQUIRED_MESSAGE);
        } else if (!phone.matches(UserConstants.PHONE_REGEX)) {
            errors.add(UserConstants.PHONE_INVALID_FORMAT_MESSAGE);
        }
    }

    private static void validateBirthDate(LocalDate birthDate, List<String> errors) {
        if (birthDate == null) {
            errors.add(UserConstants.BIRTHDATE_REQUIRED_MESSAGE);
        } else if (birthDate.isAfter(LocalDate.now())) {
            errors.add(UserConstants.BIRTHDATE_FUTURE_MESSAGE);
        } else {
            int age = Period.between(birthDate, LocalDate.now()).getYears();
            if (age < UserConstants.AGE_ADULT) {
                errors.add(UserConstants.USER_UNDERAGE_MESSAGE);
            }
        }
    }

    private static void validateEmail(String email, List<String> errors) {
        if (isNullOrBlank(email)) {
            errors.add(UserConstants.EMAIL_REQUIRED_MESSAGE);
        } else if (!email.matches(UserConstants.EMAIL_REGEX)) {
            errors.add(UserConstants.EMAIL_INVALID_FORMAT_MESSAGE);
        }
    }

    private static void validatePassword(String password, List<String> errors) {
        if (isNullOrBlank(password)) {
            errors.add(UserConstants.PASSWORD_REQUIRED_MESSAGE);
        }
    }

    private static boolean isNullOrBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

}
