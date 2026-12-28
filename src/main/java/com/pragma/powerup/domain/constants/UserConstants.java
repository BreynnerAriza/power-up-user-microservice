package com.pragma.powerup.domain.constants;

public final class UserConstants {

    private UserConstants() {
        throw new IllegalStateException("Utility / Constants class");
    }

    public static final class Rules {

        private Rules() {
            throw new IllegalStateException("Utility / Constants class");
        }

        public static final String DNI_REGEX = "^[0-9]+$";
        public static final String PHONE_REGEX = "^(\\+[0-9]{1,12}|[0-9]{1,13})$";
        public static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        public static final Integer AGE_ADULT = 18;
        public static final String DATE_FORMAT = "yyyy-MM-dd";

    }

    public static final class ErrorMessages {

        private ErrorMessages() {
            throw new IllegalStateException("Utility / Constants class");
        }

        public static final String USER_DATA_REQUIRED = "User data is required.";
        public static final String USER_ID_INVALID = "User id must be a positive number.";
        public static final String USER_NOT_FOUND = "User with id '%d' does not exist.";

        public static final String NAME_REQUIRED = "Name is required.";
        public static final String LASTNAME_REQUIRED = "Last name is required.";

        public static final String DNI_REQUIRED = "Identity document is required.";
        public static final String DNI_INVALID_FORMAT = "Identity document must contain only numeric characters.";
        public static final String DNI_ALREADY_EXISTS = "A user with identity document '%s' already exists.";

        public static final String PHONE_REQUIRED = "Phone number is required.";
        public static final String PHONE_INVALID_FORMAT = "Phone number must contain at most 13 numeric characters and may include the '+' symbol.";

        public static final String BIRTHDATE_REQUIRED = "Birth date is required.";
        public static final String BIRTHDATE_FUTURE = "Birth date cannot be a future date.";
        public static final String USER_UNDERAGE = "User must be of legal age.";

        public static final String EMAIL_REQUIRED = "Email is required.";
        public static final String EMAIL_INVALID_FORMAT = "Email format is not valid.";
        public static final String EMAIL_ALREADY_EXISTS = "A user with email '%s' already exists.";

        public static final String PASSWORD_REQUIRED = "Password is required.";

    }

}
