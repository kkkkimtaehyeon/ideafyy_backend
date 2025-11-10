package com.kth.softlaunchers.dto.idea;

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
}
