package com.kth.softlaunchers.common.exception;

public class IdeaPostNotFound extends RuntimeException{
    public IdeaPostNotFound(Long id) {
        super("idea post not found: " + id);
    }
}
