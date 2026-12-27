package com.pragma.powerup.application.openapi;

public class UserSchemaConstants {

    private UserSchemaConstants() {
        throw new IllegalStateException("Utility / Constants class");
    }

    public static final String SCHEMA_CREATE_OWNER_REQUEST_DESCRIPTION = "Request model for creating a user with the Owner role";
    public static final String SCHEMA_OWNER_CREATED_RESPONSE_DESCRIPTION = "Response model with the successfully created Owner user data";

    public static final String SCHEMA_ID_DESCRIPTION = "Unique user identifier";
    public static final String SCHEMA_NAME_DESCRIPTION = "User first name";
    public static final String SCHEMA_LASTNAME_DESCRIPTION = "User last name";
    public static final String SCHEMA_DNI_DESCRIPTION = "Numeric user identity document";
    public static final String SCHEMA_PHONE_DESCRIPTION = "Phone number (up to 13 digits, may include the '+' prefix)";
    public static final String SCHEMA_BIRTHDATE_DESCRIPTION = "Birth date in yyyy-MM-dd format (must be of legal age)";
    public static final String SCHEMA_EMAIL_DESCRIPTION = "Valid user email address";
    public static final String SCHEMA_PASSWORD_DESCRIPTION = "User access password (will be encrypted)";

    public static final String SCHEMA_ID_EXAMPLE = "1";
    public static final String SCHEMA_NAME_EXAMPLE = "Juan";
    public static final String SCHEMA_LASTNAME_EXAMPLE = "Pérez";
    public static final String SCHEMA_DNI_EXAMPLE = "1098765432";
    public static final String SCHEMA_PHONE_EXAMPLE = "+573005698325";
    public static final String SCHEMA_BIRTHDATE_EXAMPLE = "1995-05-20";
    public static final String SCHEMA_EMAIL_EXAMPLE = "juan.perez@correo.com";
    public static final String SCHEMA_PASSWORD_EXAMPLE = "Password123*";

}
