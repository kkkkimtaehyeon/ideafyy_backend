package com.kth.softlaunchers.dto.comment;

import lombok.Getter;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
public class CommentResponse2 {

    private final Long id;
    private final String content;
    private final boolean isDeleted;
    private final ZonedDateTime createdAt;
    private final ZonedDateTime updatedAt;
    private final Long parentId;
    private final CommentUserResponse2 user;
    private List<CommentResponse2> childComments;

    public CommentResponse2(Long id, String content, boolean isDeleted, ZonedDateTime createdAt, ZonedDateTime updatedAt, Long parentId,
                            Long userId, String username, String profileImageUrl) {
        this.id = id;
        this.content = content;
        this.isDeleted = isDeleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.parentId = parentId;
        this.user = new CommentUserResponse2(userId, username, profileImageUrl);
    }

    public void addChild(CommentResponse2 child) {
        if (childComments == null) {
            childComments = new ArrayList<>();
        }
        childComments.add(child);
    }
}

record CommentUserResponse2(Long userId, String username, String profileImageUrl) {

}