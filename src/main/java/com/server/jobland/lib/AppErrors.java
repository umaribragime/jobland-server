package com.server.jobland.lib;

public class AppErrors {
    public static final String INVALID_PHONE_NUMBER = "invalid phone number format!";
    public static final String NICK_OR_PHONE_USED = "member nick or phone number already used!";
    public static final String SOMETHING_WENT_WRONG = "something went wrong!";
    public static final String ADMIN_SIGNUP_NOT_ALLOWED = "admin signup is not allowed!";
    public static final String LOGIN_FAILED = "username or password is incorrect!";
    public static final String INACTIVE_USER = "your account is blocked or inactive!";
    public static final String UNAUTHENTICATED = "You are not authenticated, please login first!";
    public static final String ACCESS_DENIED = "Allowed only for authenticated users with a correct role!";
    public static final String DATA_NOT_FOUND = "data not found!";
    public static final String FAILED_TO_CREATE = "failed to create, try again!";
    public static final String EXISTING_RECORD = "a record already exists";
    public static final String CANNOT_DELETE_APPLICATION = "you can only delete applcations that are in SUBMITTED and VIEWED status";
    public static final String FILE_IS_EMPTY = "file is empty!";
    public static final String ONLY_IMAGES_ALLOWED = "only images allowed (jpag, jpg, png, svg)!";
    public static final String INVALID_TARGET_DIRECTORY = "invalid target directory!";
}
