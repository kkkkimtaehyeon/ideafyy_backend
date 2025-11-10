package com.kth.softlaunchers.service.comment;

import com.kth.softlaunchers.common.exception.CommentNotFound;
import com.kth.softlaunchers.common.exception.UserAuthorizationException;
import com.kth.softlaunchers.dto.comment.CommentEditRequest;
import com.kth.softlaunchers.dto.comment.CommentResponse;
import com.kth.softlaunchers.dto.comment.CommentUploadRequest;
import com.kth.softlaunchers.entity.comment.Comment;
import com.kth.softlaunchers.entity.idea.IdeaPost;
import com.kth.softlaunchers.entity.user.User;
import com.kth.softlaunchers.repository.comment.CommentRepository;
import com.kth.softlaunchers.service.idea.IdeaPostService;
import com.kth.softlaunchers.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Service
public class CommentService {
    private final CommentRepository commentRepository;
    private final UserService userService;
    private final IdeaPostService ideaPostService;

    @Transactional
    public Long uploadComment(Long userId, Long ideaPostId, CommentUploadRequest request) {
        User user = userService.validateUser(userId);
        IdeaPost ideaPost = ideaPostService.validateIdeaPost(ideaPostId);

        Comment comment = commentRepository.save(
                Comment.builder()
                        .content(request.content())
                        .ideaPost(ideaPost)
                        .user(user)
                        .build()
        );
        Long parentCommentId = request.parentCommentId();
        // 부모 commment 가 있으면 자식 comment 로 추가
        if (parentCommentId != null) {
            Comment parentComment = commentRepository.findById(parentCommentId)
                    .orElseThrow(() -> new CommentNotFound(parentCommentId));
            parentComment.addChildComment(comment);
        }
        ideaPost.increaseCommentCount();
        return comment.getId();
    }

    public List<CommentResponse> getCommentList(Long ideaPostId) {
        List<Comment> commentList = commentRepository.findAllByIdeaPostId(ideaPostId);
        return commentList.stream().map(CommentResponse::new).toList();
    }

    @Transactional
    public void editComment(Long userId, Long commentId, CommentEditRequest request) {
        Comment comment = commentRepository.findById(commentId).orElseThrow(() -> new CommentNotFound(commentId));
        if (Objects.equals(comment.getUser().getId(), userId)) {
            comment.editContent(request.content());
        } else {
            throw new UserAuthorizationException("user(" + userId + ")is not authorized to edit this comment(" + commentId + ")");
        }
    }

    @Transactional
    public void removeComment(Long userId, Long commentId) {
        Comment comment = commentRepository.findById(commentId).orElseThrow(() -> new CommentNotFound(commentId));
        if (Objects.equals(comment.getUser().getId(), userId)) {
            // soft delete 처리
            comment.markAsDeleted();
        } else {
            throw new UserAuthorizationException("user(" + userId + ")is not authorized to delete this comment(" + commentId + ")");
        }
    }
}
