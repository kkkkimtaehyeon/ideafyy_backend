package com.kth.softlaunchers.common.exception;

public class UserNotFound extends RuntimeException {

    public UserNotFound(Long userId) {
        super("user not found: " + userId);
    }
}
