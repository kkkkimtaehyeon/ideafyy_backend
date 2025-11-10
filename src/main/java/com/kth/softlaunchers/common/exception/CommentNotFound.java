package com.kth.softlaunchers.common.exception;

public class CommentNotFound extends RuntimeException {
    public CommentNotFound(Long id) {
        super("comment not found: " + id);
    }
}
