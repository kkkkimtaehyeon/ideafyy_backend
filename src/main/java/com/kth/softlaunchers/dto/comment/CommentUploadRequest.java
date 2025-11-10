package com.kth.softlaunchers.dto.comment;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.*;

public record CommentUploadRequest(

        @NotBlank(message = "Content is required.")
        @Size(min = 1, max = 500, message = "Content must be 1~500 characters")
        String content,

        @Nullable Long parentCommentId
) {
}
