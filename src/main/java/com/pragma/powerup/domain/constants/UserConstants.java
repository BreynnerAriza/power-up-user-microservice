package com.pragma.powerup.domain.constants;

public class UserConstants {

    private UserConstants() {
        throw new IllegalStateException("Utility / Constants class");
    }

    public static final String USER_DATA_REQUIRED_MESSAGE = "User data is required.";

    public static final String NAME_REQUIRED_MESSAGE = "Name is required.";

    public static final String LASTNAME_REQUIRED_MESSAGE = "Last name is required.";

    public static final String DNI_REGEX = "^[0-9]+$";
    public static final String DNI_REQUIRED_MESSAGE = "Identity document is required.";
    public static final String DNI_INVALID_FORMAT_MESSAGE = "Identity document must contain only numeric characters.";
    public static final String DNI_ALREADY_EXISTS_MESSAGE = "A user with identity document '%s' already exists.";

    public static final String PHONE_REGEX = "^(\\+[0-9]{1,12}|[0-9]{1,13})$";
    public static final String PHONE_REQUIRED_MESSAGE = "Phone number is required.";
    public static final String PHONE_INVALID_FORMAT_MESSAGE = "Phone number must contain at most 13 numeric characters and may include the '+' symbol.";

    public static final Integer AGE_ADULT = 18;
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String BIRTHDATE_REQUIRED_MESSAGE = "Birth date is required.";
    public static final String BIRTHDATE_FUTURE_MESSAGE = "Birth date cannot be a future date.";
    public static final String USER_UNDERAGE_MESSAGE = "User must be of legal age.";

    public static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    public static final String EMAIL_REQUIRED_MESSAGE = "Email is required.";
    public static final String EMAIL_INVALID_FORMAT_MESSAGE = "Email format is not valid.";
    public static final String EMAIL_ALREADY_EXISTS_MESSAGE = "A user with email '%s' already exists.";

    public static final String PASSWORD_REQUIRED_MESSAGE = "Password is required.";

}

