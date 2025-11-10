package com.kth.softlaunchers.controller.idea;

import com.kth.softlaunchers.dto.idea.IdeaRatingResponse;
import com.kth.softlaunchers.service.idea.IdeaRatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RequestMapping("/api")
@RestController
public class IdeaRatingController {
    private final IdeaRatingService ideaRatingService;

    @PostMapping("/ideas/{id}/ratings")
    public ResponseEntity<?> rateIdea(@PathVariable("id") Long ideaPostId,
                                      @RequestParam("rating") Integer rating) {
        Long userId = 1L; // TODO: 인증 로직이 추가되면 수정 필요
        ideaRatingService.rateIdea(userId, ideaPostId, rating);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/ideas/{id}/ratings")
    public ResponseEntity<?> getIdeaRating(@PathVariable("id") Long ideaPostId) {
        Long userId = 1L; // TODO: 인증 로직이 추가되면 수정 필요
//        Integer userRating = ideaRatingService.getUserRating(userId, ideaPostId);
        IdeaRatingResponse response = ideaRatingService.getIdeaRatings(userId, ideaPostId);
        return ResponseEntity.ok(response);
    }
}
