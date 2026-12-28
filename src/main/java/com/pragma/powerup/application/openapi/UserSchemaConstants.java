package com.pragma.powerup.application.openapi;

public final class UserSchemaConstants {

    private UserSchemaConstants() {
        throw new IllegalStateException("Utility / Constants class");
    }

    public static final class Dtos {

        private Dtos() {
            throw new IllegalStateException("Utility / Constants class");
        }

        public static final String CREATE_OWNER_REQUEST_DESCRIPTION = "Request model for creating a user with the Owner role";
        public static final String OWNER_CREATED_RESPONSE_DESCRIPTION = "Response model with the successfully created Owner user data";

    }

    public static final class Fields {

        private Fields() {
            throw new IllegalStateException("Utility / Constants class");
        }

        public static final String ID_DESCRIPTION = "Unique user identifier";
        public static final String ID_EXAMPLE = "1";

        public static final String NAME_DESCRIPTION = "User first name";
        public static final String NAME_EXAMPLE = "Juan";

        public static final String LASTNAME_DESCRIPTION = "User last name";
        public static final String LASTNAME_EXAMPLE = "Pérez";

        public static final String DNI_DESCRIPTION = "Numeric user identity document";
        public static final String DNI_EXAMPLE = "1098765432";

        public static final String PHONE_DESCRIPTION = "Phone number (up to 13 digits, may include the '+' prefix)";
        public static final String PHONE_EXAMPLE = "+573005698325";

        public static final String BIRTHDATE_DESCRIPTION = "Birth date in yyyy-MM-dd format (must be of legal age)";
        public static final String BIRTHDATE_EXAMPLE = "1995-05-20";

        public static final String EMAIL_DESCRIPTION = "Valid user email address";
        public static final String EMAIL_EXAMPLE = "juan.perez@correo.com";

        public static final String PASSWORD_DESCRIPTION = "User access password (will be encrypted)";
        public static final String PASSWORD_EXAMPLE = "Password123*";

    }

}
