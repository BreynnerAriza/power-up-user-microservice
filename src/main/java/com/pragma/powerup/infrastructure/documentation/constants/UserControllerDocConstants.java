package com.pragma.powerup.infrastructure.documentation.constants;

public final class UserControllerDocConstants {

    private UserControllerDocConstants() {
        throw new IllegalStateException("Utility / Documentation constants class");
    }

    public static final class Common {

        private Common() {
            throw new IllegalStateException("Utility / Documentation constants class");
        }

        public static final String RESPONSE_200_CODE = "200";
        public static final String RESPONSE_201_CODE = "201";
        public static final String RESPONSE_400_CODE = "400";
        public static final String RESPONSE_404_CODE = "404";
        public static final String RESPONSE_409_CODE = "409";

        public static final String RESPONSE_400_DESCRIPTION = "Invalid input data";

        public static final String USER_ID_PARAM_DESCRIPTION = "Unique identifier of the user";
        public static final String USER_ID_PARAM_EXAMPLE = "1";

    }

    public static final class CreateOwner {

        private CreateOwner() {
            throw new IllegalStateException("Utility / Documentation constants class");
        }

        public static final String SUMMARY = "Create a new owner";
        public static final String RESPONSE_201_DESCRIPTION = "Owner created successfully";
        public static final String RESPONSE_404_DESCRIPTION = "Role not found";
        public static final String RESPONSE_409_DESCRIPTION = "User already exists";

    }

    public static final class IsOwner {

        private IsOwner() {
            throw new IllegalStateException("Utility / Documentation constants class");
        }

        public static final String SUMMARY = "Validate whether a user has the owner role";
        public static final String RESPONSE_200_DESCRIPTION = "Validation completed successfully";
        public static final String RESPONSE_404_DESCRIPTION = "User not found";

    }

}
