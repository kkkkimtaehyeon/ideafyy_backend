package com.kth.softlaunchers.dto.comment;

import lombok.Getter;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
public class CommentResponse2 {

    private final Long id;
    private final String content;
    private final ZonedDateTime createdAt;
    private final Long parentId;
    private final CommentUserResponse2 user;
    private List<CommentResponse2> childComments;

    public CommentResponse2(Long id, String content, ZonedDateTime createdAt, Long parentId,
                            Long userId, String username, String profileImageUrl) {
        this.id = id;
        this.content = content;
        this.createdAt = createdAt;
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