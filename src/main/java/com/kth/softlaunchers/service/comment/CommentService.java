package com.kth.softlaunchers.service.comment;

import com.kth.softlaunchers.common.exception.CommentNotFound;
import com.kth.softlaunchers.common.exception.UserAuthorizationException;
import com.kth.softlaunchers.dto.comment.CommentEditRequest;
import com.kth.softlaunchers.dto.comment.CommentResponse2;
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

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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

    // 수정 후
    public List<CommentResponse2> getCommentList2(Long ideaPostId) {
        List<CommentResponse2> commentList = commentRepository.findAllByIdeaPostId2(ideaPostId);
        Map<Long, CommentResponse2> commentMap = new LinkedHashMap<>();
        for(CommentResponse2 comment: commentList) {
            Long parentId = comment.getParentId();

            if (parentId == null) { // 자신이 부모 comment 이면
                commentMap.put(comment.getId(), comment);
            } else { // 부모 comment 가 있으면 자식 comment 로 추가
                CommentResponse2 parent = commentMap.get(parentId);
                parent.addChild(comment);
            }
        }
        return commentMap.values().stream().toList();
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
        comment.getIdeaPost().decreaseCommentCount();
        if (Objects.equals(comment.getUser().getId(), userId)) {
            // soft delete 처리
            comment.markAsDeleted();
//            commentRepository.delete(comment);
        } else {
            throw new UserAuthorizationException("user(" + userId + ")is not authorized to delete this comment(" + commentId + ")");
        }
    }
}
