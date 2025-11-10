package com.kth.softlaunchers.dto.idea;

import com.kth.softlaunchers.enums.idea.IdeaCategory;
import com.kth.softlaunchers.enums.idea.IdeaStage;

import java.util.LinkedHashMap;
import java.util.List;

public record IdeaPostEditRequest(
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
        LinkedHashMap<String, String> urls,
        List<IdeaPostEditAttachment> attachments,
        List<IdeaPostEditAttachmentMetadata> fileMetadatas
) {
    public List<Long> getAttachmentIds() {
        return attachments.stream().map(IdeaPostEditAttachment::id).toList();
    }
}



