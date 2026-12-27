package com.pragma.powerup.infrastructure.documentation.constants;

public final class UserControllerDocConstants {

    private UserControllerDocConstants() {
        throw new IllegalStateException("Utility / Documentation constants class");
    }

    public static final String CREATE_OWNER_SUMMARY = "Create a new owner";

    public static final String RESPONSE_201_CODE = "201";
    public static final String RESPONSE_201_DESCRIPTION = "Owner created successfully";

    public static final String RESPONSE_400_CODE = "400";
    public static final String RESPONSE_400_DESCRIPTION = "Invalid input data";

    public static final String RESPONSE_404_CODE = "404";
    public static final String RESPONSE_404_DESCRIPTION = "Role not found";

    public static final String RESPONSE_409_CODE = "409";
    public static final String RESPONSE_409_DESCRIPTION = "User already exists";

}
