package com.kth.softlaunchers.dto.comment;

import com.kth.softlaunchers.entity.comment.Comment;
import com.kth.softlaunchers.entity.user.User;

import java.time.ZonedDateTime;
import java.util.List;

public record CommentResponse(
        Long id,
//        int rate,
        String content,
        ZonedDateTime createdAt,
        CommentUserResponse user,
        List<CommentResponse> childComments
) {
    public CommentResponse(Comment comment) {
        this(
                comment.getId(),
//                comment.getRate(),
                comment.getContent(),
                comment.getCreatedAt(),
                new CommentUserResponse(comment.getUser()),
                comment.getChildComments() == null ? null : comment.getChildComments().stream().map(CommentResponse::new).toList()
        );
    }
}

record CommentUserResponse(
        Long userId,
        String username,
        String profileImageUrl
) {
    CommentUserResponse(User user) {
        this(user.getId(), user.getUsername(), user.getProfileImageUrl());
    }
}