package com.kth.softlaunchers.dto.idea;

public record IdeaPostEditAttachment(
        Long id,
        String fileUrl,
        String description
) {
}