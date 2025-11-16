package com.kth.softlaunchers.controller.idea;

import com.kth.softlaunchers.common.annotations.LoginUser;
import com.kth.softlaunchers.common.config.CustomUserDetails;
import com.kth.softlaunchers.dto.idea.*;
import com.kth.softlaunchers.service.idea.IdeaPostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api/ideas")
@RestController
public class IdeaPostController {
    private final IdeaPostService ideaPostService;

    // idea 업로드
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadIdeaPost(@LoginUser Long userId,
                                            @Valid @RequestPart("data") IdeaPostUploadRequest request,
                                            @RequestPart(value = "files", required = false) List<MultipartFile> files) {
        Long ideaId = ideaPostService.uploadIdeaPost(userId, request, files);
        return ResponseEntity.ok().body(ideaId);
    }

    // idea 목록 조회
    @GetMapping
    public ResponseEntity<?> getIdeaPostList(@Valid @ModelAttribute IdeaPostSearchRequest searchRequest,
                                             @RequestParam(required = false, defaultValue = "0") Integer page,
                                             @RequestParam(required = false, defaultValue = "16") Integer size,
                                             @RequestParam(required = false, defaultValue = "createdAt") String sortBy,
                                             @RequestParam(required = false, defaultValue = "desc") String sortDir) {
        Page<IdeaPostSimpleResponse> ideaList = ideaPostService.getIdeaPostList(searchRequest, page, size, sortBy, sortDir);
        return ResponseEntity.ok().body(ideaList);
    }

    // 내 idea 목록 조회
    @GetMapping("/me")
    public ResponseEntity<?> getMyIdeaPostList(@LoginUser Long userId,
                                               @RequestParam(required = false, defaultValue = "0") Integer page,
                                               @RequestParam(required = false, defaultValue = "16") Integer size) {
        Page<IdeaPostSimpleResponse> ideaList = ideaPostService.getMyIdeaPostList(userId, page, size);
        return ResponseEntity.ok().body(ideaList);
    }

    // idea 상세 조회
    @GetMapping("/{id}")
    public ResponseEntity<?> getIdeaPostDetail(@PathVariable Long id) {
        IdeaPostDetailResponse ideaPostDetail = ideaPostService.getIdeaPostDetail(id);
        return ResponseEntity.ok(ideaPostDetail);
    }

    @GetMapping("/{id}/similar")
    public ResponseEntity<?> getSimilarIdeaPostList(@PathVariable("id") Long id) {
        List<SimilarIdeaPostResponse> response = ideaPostService.getSimilarIdeaPostList(id);
        return ResponseEntity.ok(response);
    }

    // idea 수정
    @PutMapping("{id}")
    public ResponseEntity<?> editIdeaPost(@PathVariable("id") Long ideaPostId,
                                          @LoginUser Long userId,
                                          @Valid @RequestPart("data") IdeaPostEditRequest editRequest,
                                          @RequestPart(value = "files", required = false) List<MultipartFile> files) {
        ideaPostService.editIdeaPost(userId, ideaPostId, editRequest, files);
        return ResponseEntity.ok().build();
    }

    // idea 삭제
    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteIdeaPost(@LoginUser Long userId,
                                            @PathVariable("id") Long ideaPostId) {
        ideaPostService.removeIdeaPost(userId, ideaPostId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
