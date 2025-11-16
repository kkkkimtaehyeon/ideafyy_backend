package com.kth.softlaunchers.dto.idea;

import com.kth.softlaunchers.entity.idea.IdeaPost;

import java.time.ZonedDateTime;

public record IdeaPostSimpleResponse(
        Long id,
        String title,
        String thumbnailUrl,
        String category,
        String summary,
        ZonedDateTime createdAt,
        Integer likeCount,
        Integer commentCount,
        Integer viewCount
) {
    public IdeaPostSimpleResponse(IdeaPost ideaPost) {
        this(
                ideaPost.getId(),
                ideaPost.getTitle(),
                ideaPost.getThumbnailUrl(),
                ideaPost.getCategory().displayName,
                ideaPost.getSummary(),
                ideaPost.getCreatedAt(),
                ideaPost.getLikeCount(),
                ideaPost.getCommentCount(),
                ideaPost.getViewCount()
        );
    }
}
