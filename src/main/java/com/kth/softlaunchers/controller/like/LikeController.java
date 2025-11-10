package com.kth.softlaunchers.controller.like;

import com.kth.softlaunchers.common.annotations.LoginUser;
import com.kth.softlaunchers.dto.like.LikeResponse;
import com.kth.softlaunchers.service.like.LikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RequestMapping("/api/ideas/{id}/likes")
@RestController
public class LikeController {
    private final LikeService likeService;

    @PostMapping
    public ResponseEntity<?> likeIdeaPost(@LoginUser Long userId,
                                          @PathVariable("id") Long ideaPostId) {
        likeService.likeIdeaPost(userId, ideaPostId);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<?> getLikes(@LoginUser Long userId,
                                      @PathVariable("id") Long ideaPostId) {
        LikeResponse response = likeService.getLikeCountAndIsUserLiked(userId, ideaPostId);
        return ResponseEntity.ok().body(response);
    }
}
