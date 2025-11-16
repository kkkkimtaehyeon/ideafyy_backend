package com.kth.softlaunchers.dto.idea;

import com.kth.softlaunchers.entity.idea.IdeaPost;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;

public record IdeaPostDetailResponse(
        // idea post
        long id,
        String title,
        String summary,
        String category,
        String stage,
        String problem,
        String solution,
        String targetUser,
        String feedback,
        String revenueModel,
        String techStacks,
        String alternatives,
        String keyMetrics,
        Integer viewCount,
        Integer commentCount,
        Integer likeCount,
        ZonedDateTime createdAt,
        Map<String, String> urls,
        List<IdeaPostAttachmentResponse> attachments,
        IdeaPostUserResponse user
) {
    public IdeaPostDetailResponse(IdeaPost ideaPost) {
        this(
                ideaPost.getId(),
                ideaPost.getTitle(),
                ideaPost.getSummary(),
                ideaPost.getCategory().displayName,
                ideaPost.getStage().displayName,
                ideaPost.getProblem(),
                ideaPost.getSolution(),
                ideaPost.getTargetUser(),
                ideaPost.getFeedback(),
                ideaPost.getRevenueModel(),
                ideaPost.getTechStacks(),
                ideaPost.getAlternatives(),
                ideaPost.getKeyMetrics(),
                ideaPost.getViewCount(),
                ideaPost.getCommentCount(),
                ideaPost.getLikeCount(),
                ideaPost.getCreatedAt(),
                ideaPost.getUrlMap(),
                ideaPost.getAttachments().stream()
                        .map(attachment -> new IdeaPostAttachmentResponse(attachment.getId(), attachment.getFileUrl(), attachment.getDescription()))
                        .toList(),
                new IdeaPostUserResponse(ideaPost.getUser().getId(), ideaPost.getUser().getUsername(), ideaPost.getUser().getProfileImageUrl())
        );
    }

}

record IdeaPostAttachmentResponse(
        Long id,
        String fileUrl,
        String description
) {
}


record IdeaPostUserResponse(
        Long userId,
        String username,
        String profileImageUrl
) {
}