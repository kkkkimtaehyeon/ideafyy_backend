package com.kth.softlaunchers.controller.user;

import com.kth.softlaunchers.common.config.CustomUserDetails;
import com.kth.softlaunchers.dto.idea.IdeaPostSimpleResponse;
import com.kth.softlaunchers.dto.user.UserDetailResponse;
import com.kth.softlaunchers.service.idea.IdeaPostService;
import com.kth.softlaunchers.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api/users")
@RestController
public class UserController {
    private final UserService userService;
    private final IdeaPostService ideaPostService;

    @GetMapping("/me")
    public ResponseEntity<?> getMyDetailInfo(@AuthenticationPrincipal CustomUserDetails userDetails) {
        Long userId = userDetails.getUser().getId();
//        Long userId = 1L;
        UserDetailResponse response = userService.getUserDetailInfo(userId);
        return ResponseEntity.ok(response);

    }

    // 유저 상세 조회
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserDetail(@PathVariable("id") Long userId) {
        UserDetailResponse response = userService.getUserDetailInfo(userId);
        return ResponseEntity.ok(response);
    }

    // 유저 ideaPost 목록 조회
    @GetMapping("/{id}/ideas")
    public ResponseEntity<?> getUserIdeaPostList(@PathVariable("id") Long userId) {
        List<IdeaPostSimpleResponse> response = ideaPostService.getUserIdeaPostList(userId);
        return ResponseEntity.ok(response);
    }
}
