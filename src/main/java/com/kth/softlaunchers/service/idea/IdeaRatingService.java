package com.kth.softlaunchers.service.idea;

import com.kth.softlaunchers.dto.idea.IdeaRatingResponse;
import com.kth.softlaunchers.entity.idea.IdeaPost;
import com.kth.softlaunchers.entity.idea.IdeaRating;
import com.kth.softlaunchers.entity.user.User;
import com.kth.softlaunchers.repository.idea.IdeaRatingRepository;
import com.kth.softlaunchers.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class IdeaRatingService {
    private final IdeaRatingRepository ideaRatingRepository;
    private final UserService userService;
    private final IdeaPostService ideaPostService;

    @Transactional
    public void rateIdea(Long userId, Long ideaPostId, Integer rating) {
        User user = userService.validateUser(userId);
        IdeaPost ideaPost = ideaPostService.validateIdeaPost(ideaPostId);

        IdeaRating ideaRating = ideaRatingRepository.findByUserIdAndIdeaPostId(userId, ideaPostId);
        if (ideaRating != null) {
            ideaRating.editRating(rating);
        } else {
            ideaRating = new IdeaRating(rating, ideaPost, user);
        }
        ideaRatingRepository.save(ideaRating);
    }

    @Transactional(readOnly = true)
    public Integer getUserRating(Long userId, Long ideaPostId) {
        IdeaRating ideaRating = ideaRatingRepository.findByUserIdAndIdeaPostId(userId, ideaPostId);
        return ideaRating != null ? ideaRating.getRating() : null;
    }

    @Transactional(readOnly = true)
    public IdeaRatingResponse getIdeaRatings(Long userId, Long ideaPostId) {
        IdeaPost ideaPost = ideaPostService.validateIdeaPost(ideaPostId);
        IdeaRating userRating = ideaRatingRepository.findByUserIdAndIdeaPostId(userId, ideaPostId);
        List<IdeaRating> ideaRatingList = ideaRatingRepository.findAllByIdeaPost(ideaPost);
        return new IdeaRatingResponse(
                userRating != null ? userRating.getRating() : null,
                ideaRatingList.stream().map(IdeaRating::getRating).toList()
        );
    }
}
