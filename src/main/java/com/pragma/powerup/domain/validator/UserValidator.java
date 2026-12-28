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
            throw new InvalidDataException(UserConstants.ErrorMessages.USER_DATA_REQUIRED);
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
            errors.add(UserConstants.ErrorMessages.NAME_REQUIRED);
        }
    }

    private static void validateLastname(String lastname, List<String> errors) {
        if (isNullOrBlank(lastname)) {
            errors.add(UserConstants.ErrorMessages.LASTNAME_REQUIRED);
        }
    }

    private static void validateDni(String dni, List<String> errors) {
        if (isNullOrBlank(dni)) {
            errors.add(UserConstants.ErrorMessages.DNI_REQUIRED);
        } else if (!dni.matches(UserConstants.Rules.DNI_REGEX)) {
            errors.add(UserConstants.ErrorMessages.DNI_INVALID_FORMAT);
        }
    }

    private static void validatePhone(String phone, List<String> errors) {
        if (isNullOrBlank(phone)) {
            errors.add(UserConstants.ErrorMessages.PHONE_REQUIRED);
        } else if (!phone.matches(UserConstants.Rules.PHONE_REGEX)) {
            errors.add(UserConstants.ErrorMessages.PHONE_INVALID_FORMAT);
        }
    }

    private static void validateBirthDate(LocalDate birthDate, List<String> errors) {
        if (birthDate == null) {
            errors.add(UserConstants.ErrorMessages.BIRTHDATE_REQUIRED);
        } else if (birthDate.isAfter(LocalDate.now())) {
            errors.add(UserConstants.ErrorMessages.BIRTHDATE_FUTURE);
        } else {
            int age = Period.between(birthDate, LocalDate.now()).getYears();
            if (age < UserConstants.Rules.AGE_ADULT) {
                errors.add(UserConstants.ErrorMessages.USER_UNDERAGE);
            }
        }
    }

    private static void validateEmail(String email, List<String> errors) {
        if (isNullOrBlank(email)) {
            errors.add(UserConstants.ErrorMessages.EMAIL_REQUIRED);
        } else if (!email.matches(UserConstants.Rules.EMAIL_REGEX)) {
            errors.add(UserConstants.ErrorMessages.EMAIL_INVALID_FORMAT);
        }
    }

    private static void validatePassword(String password, List<String> errors) {
        if (isNullOrBlank(password)) {
            errors.add(UserConstants.ErrorMessages.PASSWORD_REQUIRED);
        }
    }

    private static boolean isNullOrBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

}
