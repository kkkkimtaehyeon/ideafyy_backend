package com.kth.softlaunchers.dto.idea;

public record SimilarIdeaPostResponse(
        Long id,
        String title,
        String summary,
        Float distance
) {
}
