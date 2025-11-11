package com.kth.softlaunchers.controller.comment;

import com.kth.softlaunchers.common.annotations.LoginUser;
import com.kth.softlaunchers.dto.comment.CommentEditRequest;
import com.kth.softlaunchers.dto.comment.CommentResponse2;
import com.kth.softlaunchers.dto.comment.CommentUploadRequest;
import com.kth.softlaunchers.service.comment.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api")
@RestController
public class CommentController {
    private final CommentService commentService;

    @PostMapping("/ideas/{id}/comments")
    public ResponseEntity<?> uploadComment(@LoginUser Long userId,
                                           @PathVariable("id") Long ideaPostId,
                                           @Valid @RequestBody CommentUploadRequest request) {
        Long commentId = commentService.uploadComment(userId, ideaPostId, request);
        return ResponseEntity.ok(null);
    }

    @GetMapping("/ideas/{id}/comments")
    public ResponseEntity<?> getCommentList(@PathVariable("id") Long ideaPostId) {
        List<CommentResponse2> commentResponseList = commentService.getCommentList2(ideaPostId);
        return ResponseEntity.ok(commentResponseList);
    }

    @DeleteMapping("/comments/{id}")
    public ResponseEntity<?> deleteComment(@LoginUser Long userId,
                                           @PathVariable("id") Long commentId) {
        commentService.removeComment(userId, commentId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/comments/{id}")
    public ResponseEntity<?> editComment(@LoginUser Long userId,
                                         @PathVariable("id") Long commentId,
                                         @Valid @RequestBody CommentEditRequest request) {
        commentService.editComment(userId, commentId, request);
        return ResponseEntity.ok().build();
    }

}
