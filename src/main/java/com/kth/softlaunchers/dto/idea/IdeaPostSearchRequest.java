package com.kth.softlaunchers.dto.idea;

import com.kth.softlaunchers.enums.idea.IdeaCategory;
import jakarta.annotation.Nullable;

public record IdeaPostSearchRequest(
        @Nullable IdeaCategory category,
        @Nullable String keyword
) {
}
