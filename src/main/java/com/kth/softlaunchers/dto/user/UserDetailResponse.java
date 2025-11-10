package com.kth.softlaunchers.dto.user;

public record UserDetailResponse(
        Long userId,
        String username,
        String introduction,
        String profileImageUrl
) {
}
