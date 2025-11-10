package com.kth.softlaunchers.controller.user;

import com.kth.softlaunchers.common.config.CustomUserDetails;
import com.kth.softlaunchers.dto.user.UserDetailResponse;
import com.kth.softlaunchers.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RequestMapping("/api/users")
@RestController
public class UserController {
    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<?> getMyDetailInfo(@AuthenticationPrincipal CustomUserDetails userDetails) {
        Long userId = userDetails.getUser().getId();
//        Long userId = 1L;
        UserDetailResponse response = userService.getUserDetailInfo(userId);
        return ResponseEntity.ok(response);

    }
}
