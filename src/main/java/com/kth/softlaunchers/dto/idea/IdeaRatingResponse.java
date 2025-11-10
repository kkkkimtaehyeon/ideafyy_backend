package com.kth.softlaunchers.dto.idea;

import java.util.List;

public record IdeaRatingResponse(
        Integer userRating,
        List<Integer> allRatings
) {
}
