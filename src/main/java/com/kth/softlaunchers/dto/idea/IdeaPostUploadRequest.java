package com.kth.softlaunchers.dto.idea;

import com.kth.softlaunchers.enums.idea.IdeaCategory;
import com.kth.softlaunchers.enums.idea.IdeaStage;

import java.util.List;
import java.util.Map;


public record IdeaPostUploadRequest(
        String title,
        String summary,
        IdeaCategory category,
        IdeaStage stage,
        String problem,
        String solution,
        String targetUser,
        String feedback,
        String revenueModel,
        String techStacks,
        String alternatives,
        String keyMetrics,
        Map<String, String> urls,
        List<IdeaPostUploadAttachmentMetadata> fileMetadatas
) {
}