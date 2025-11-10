package com.kth.softlaunchers.dto.like;

public record LikeResponse(
        int likeCount,
        boolean isUserLiked
) {
    public LikeResponse(Long likeCount, Long isUserLiked) {
        this(likeCount.intValue(), isUserLiked != null && isUserLiked.intValue() > 0);
    }
}
