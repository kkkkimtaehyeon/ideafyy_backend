package com.kth.softlaunchers.service.comment;

import com.kth.softlaunchers.common.exception.CommentNotFound;
import com.kth.softlaunchers.common.exception.IdeaPostNotFound;
import com.kth.softlaunchers.common.exception.UserNotFound;
import com.kth.softlaunchers.entity.comment.Comment;
import com.kth.softlaunchers.entity.idea.IdeaPost;
import com.kth.softlaunchers.entity.user.User;
import com.kth.softlaunchers.dto.comment.CommentUploadRequest;
import com.kth.softlaunchers.repository.comment.CommentRepository;
import com.kth.softlaunchers.service.comment.CommentService;
import com.kth.softlaunchers.service.idea.IdeaPostService;
import com.kth.softlaunchers.service.user.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
@DisplayName("CommentService 단위 테스트")
class CommentServiceTest {

    @Mock
    private CommentRepository commentRepository;

    @Mock
    private UserService userService;

    @Mock
    private IdeaPostService ideaPostService;

    @InjectMocks
    private CommentService commentService;

    private User mockUser;
    private IdeaPost mockIdeaPost;
    private CommentUploadRequest request;

    @BeforeEach
    void setUp() {
        mockUser = User.builder()
                .id(1L)
                .username("testuser")
                .email("test@example.com")
                .build();

        mockIdeaPost = IdeaPost.builder()
                .id(1L)
                .title("Test Idea")
                .summary("Test Summary")
                .build();
    }

    @Nested
    @DisplayName("일반 댓글 업로드")
    class UploadRootComment {

        @Test
        @DisplayName("성공: 부모 댓글이 없는 일반 댓글 생성")
        void uploadComment_Success_WithoutParent() {
            // given
            request = new CommentUploadRequest("Great idea!", null);

            Comment savedComment = Comment.builder()
                    .id(1L)
                    .content(request.content())
//                    .rate(request.rate())
                    .user(mockUser)
                    .ideaPost(mockIdeaPost)
                    .childComments(new ArrayList<>())
                    .build();

            given(userService.validateUser(1L)).willReturn(mockUser);
            given(ideaPostService.validateIdeaPost(1L)).willReturn(mockIdeaPost);
            given(commentRepository.save(any(Comment.class))).willReturn(savedComment);

            // when
            Long commentId = commentService.uploadComment(1L, 1L, request);

            // then
            assertThat(commentId).isEqualTo(1L);
            then(userService).should(times(1)).validateUser(1L);
            then(ideaPostService).should(times(1)).validateIdeaPost(1L);
            then(commentRepository).should(times(1)).save(any(Comment.class));
            then(commentRepository).should(never()).findById(any());
        }

        @Test
        @DisplayName("실패: 존재하지 않는 사용자")
        void uploadComment_Fail_UserNotFound() {
            // given
            request = new CommentUploadRequest("Great idea!", null);
            given(userService.validateUser(999L))
                    .willThrow(new UserNotFound(999L));

            // when & then
            assertThatThrownBy(() -> commentService.uploadComment(999L, 1L, request))
                    .isInstanceOf(UserNotFound.class);

            then(commentRepository).should(never()).save(any());
        }

        @Test
        @DisplayName("실패: 존재하지 않는 아이디어 포스트")
        void uploadComment_Fail_IdeaPostNotFound() {
            // given
            request = new CommentUploadRequest("Great idea!", null);
            given(userService.validateUser(1L)).willReturn(mockUser);
            given(ideaPostService.validateIdeaPost(999L))
                    .willThrow(new IdeaPostNotFound(999L));

            // when & then
            assertThatThrownBy(() -> commentService.uploadComment(1L, 999L, request))
                    .isInstanceOf(IdeaPostNotFound.class);

            then(commentRepository).should(never()).save(any());
        }
    }

    @Nested
    @DisplayName("대댓글 업로드")
    class UploadChildComment {

        @Test
        @DisplayName("성공: 부모 댓글이 있는 대댓글 생성")
        void uploadComment_Success_WithParent() {
            // given
            Long parentCommentId = 1L;
            request = new CommentUploadRequest("I agree with this!", parentCommentId);

            Comment parentComment = Comment.builder()
                    .id(parentCommentId)
                    .content("Parent comment")
//                    .rate(5)
                    .user(mockUser)
                    .ideaPost(mockIdeaPost)
                    .childComments(new ArrayList<>())
                    .build();

            Comment savedChildComment = Comment.builder()
                    .id(2L)
                    .content(request.content())
//                    .rate(request.rate())
                    .user(mockUser)
                    .ideaPost(mockIdeaPost)
                    .childComments(new ArrayList<>())
                    .build();

            given(userService.validateUser(1L)).willReturn(mockUser);
            given(ideaPostService.validateIdeaPost(1L)).willReturn(mockIdeaPost);
            given(commentRepository.save(any(Comment.class))).willReturn(savedChildComment);
            given(commentRepository.findById(parentCommentId)).willReturn(Optional.of(parentComment));

            // when
            Long commentId = commentService.uploadComment(1L, 1L, request);

            // then
            assertThat(commentId).isEqualTo(2L);
            assertThat(parentComment.getChildComments()).hasSize(1);
            assertThat(savedChildComment.getParentComment()).isEqualTo(parentComment);

            then(commentRepository).should(times(1)).findById(parentCommentId);
            then(commentRepository).should(times(1)).save(any(Comment.class));
        }

        @Test
        @DisplayName("실패: 존재하지 않는 부모 댓글")
        void uploadComment_Fail_ParentCommentNotFound() {
            // given
            Long parentCommentId = 999L;
            request = new CommentUploadRequest("I agree with this!", parentCommentId);

            Comment savedComment = Comment.builder()
                    .id(2L)
                    .content(request.content())
//                    .rate(request.rate())
                    .user(mockUser)
                    .ideaPost(mockIdeaPost)
                    .childComments(new ArrayList<>())
                    .build();

            given(userService.validateUser(1L)).willReturn(mockUser);
            given(ideaPostService.validateIdeaPost(1L)).willReturn(mockIdeaPost);
            given(commentRepository.save(any(Comment.class))).willReturn(savedComment);
            given(commentRepository.findById(parentCommentId)).willReturn(Optional.empty());

            // when & then
            assertThatThrownBy(() -> commentService.uploadComment(1L, 1L, request))
                    .isInstanceOf(CommentNotFound.class)
                    .hasMessageContaining("999");

            then(commentRepository).should(times(1)).save(any(Comment.class));
            then(commentRepository).should(times(1)).findById(parentCommentId);
        }
    }

        @Test
        @DisplayName("성공: 최대 길이 내용으로 댓글 생성")
        void uploadComment_Success_MaxLengthContent() {
            // given
            String maxContent = "a".repeat(500);
            request = new CommentUploadRequest(maxContent, null);

            Comment savedComment = Comment.builder()
                    .id(1L)
                    .content(request.content())
//                    .rate(request.rate())
                    .user(mockUser)
                    .ideaPost(mockIdeaPost)
                    .childComments(new ArrayList<>())
                    .build();

            given(userService.validateUser(1L)).willReturn(mockUser);
            given(ideaPostService.validateIdeaPost(1L)).willReturn(mockIdeaPost);
            given(commentRepository.save(any(Comment.class))).willReturn(savedComment);

            // when
            Long commentId = commentService.uploadComment(1L, 1L, request);

            // then
            assertThat(commentId).isEqualTo(1L);
        }
    }
