package com.kth.softlaunchers.service.like;

import com.kth.softlaunchers.dto.like.LikeResponse;
import com.kth.softlaunchers.entity.idea.IdeaPost;
import com.kth.softlaunchers.entity.like.Like;
import com.kth.softlaunchers.entity.user.User;
import com.kth.softlaunchers.repository.like.LikeRepository;
import com.kth.softlaunchers.service.idea.IdeaPostService;
import com.kth.softlaunchers.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class LikeService {
    private final LikeRepository likeRepository;
    private final UserService userService;
    private final IdeaPostService ideaPostService;

    @Transactional
    public void likeIdeaPost(Long userId, Long ideaPostId) {
        User user = userService.validateUser(userId);
        IdeaPost ideaPost = ideaPostService.validateIdeaPost(ideaPostId);

        Like like = likeRepository.findByUserIdAndIdeaPostId(userId, ideaPostId);
        // 이미 좋아요가 눌러져 있으면 좋아요 취소, 아니면 좋아요 추가
        if (like != null) {
            likeRepository.delete(like);
            ideaPost.decreaseLikeCount();
            return;
        }
        like = new Like(ideaPost, user);
        likeRepository.save(like);
        ideaPost.increaseLikeCount();
    }

    @Transactional(readOnly = true)
    public LikeResponse getLikeCountAndIsUserLiked(Long userId, Long ideaPostId) {
        // 아이디어 게시물이 존재하는지 검증
        ideaPostService.validateIdeaPost(ideaPostId);
        return likeRepository.countAndIsUserLikedLikeByIdeaPostId(userId, ideaPostId);
    }
}
