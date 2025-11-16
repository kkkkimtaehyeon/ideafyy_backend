package com.kth.softlaunchers.service.idea;

import com.kth.softlaunchers.common.exception.IdeaPostNotFound;
import com.kth.softlaunchers.common.exception.UserAuthorizationException;
import com.kth.softlaunchers.dto.idea.*;
import com.kth.softlaunchers.entity.idea.IdeaAttachment;
import com.kth.softlaunchers.entity.idea.IdeaPost;
import com.kth.softlaunchers.entity.user.User;
import com.kth.softlaunchers.repository.idea.IdeaAttachmentRepository;
import com.kth.softlaunchers.repository.idea.IdeaPostRepository;
import com.kth.softlaunchers.service.file.FileUploadService;
import com.kth.softlaunchers.service.user.UserService;
import com.kth.softlaunchers.spec.IdeaPostSpecification;
import com.kth.softlaunchers.utils.TextEmbeddingUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Service
public class IdeaPostService {
    private final IdeaPostRepository ideaPostRepository;
    private final UserService userService;
    private final FileUploadService fileUploadService;
    private final IdeaAttachmentRepository ideaAttachmentRepository;
    private final TextEmbeddingUtil textEmbeddingUtil;


    @Transactional
    public Long uploadIdeaPost(Long userId, IdeaPostUploadRequest request, List<MultipartFile> files) {
        // 유저 검증
        User user = userService.validateUser(userId);
        // idea post 저장
        IdeaPost ideaPost = IdeaPost.builder()
                .title(request.title())
                .summary(request.summary())
                .category(request.category())
                .stage(request.stage())
                .problem(request.problem())
                .solution(request.solution())
                .targetUser(request.targetUser())
                .feedback(request.feedback())
                .revenueModel(request.revenueModel())
                .techStacks(request.techStacks())
                .alternatives(request.alternatives())
                .urlMap(request.urls())
                .user(user)
                .build();
        ideaPostRepository.save(ideaPost);

        List<IdeaPostUploadAttachmentMetadata> fileMetadatas = request.fileMetadatas();
        // 파일 업로드
        if (files != null && !files.isEmpty()) {
            List<String> fileUrls = fileUploadService.uploadFiles(files);
            // idea attachments 저장
            for (int i = 0; i < files.size(); i++) {
                String description = fileMetadatas.get(i).description();
                MultipartFile file = files.get(i);
                ideaAttachmentRepository.save(IdeaAttachment.builder()
                        .fileUrl(fileUrls.get(i))
                        .fileName(file.getOriginalFilename())
                        .fileType(file.getContentType())
                        .description(description)
                        .ideaPost(ideaPost)
                        .build()
                );
            }
            // 썸네일 설정
            ideaPost.setThumbnailUrl(fileUrls.get(0));
        }
        // TODO: 비동기처리
        String text = String.format("summary: %s, problem: %s, solution: %s", ideaPost.getSummary(), ideaPost.getProblem(), ideaPost.getSolution());
        float[] summaryEmbedding = textEmbeddingUtil.embedText(text);
        ideaPost.setSummaryEmbedding(summaryEmbedding);

        return ideaPost.getId();
    }

    @Transactional(readOnly = true)
    public Page<IdeaPostSimpleResponse> getIdeaPostList(IdeaPostSearchRequest request,
                                                        Integer page, Integer size, String sortBy, String sortDir) {
        Specification<IdeaPost> spec = IdeaPostSpecification.isNotDeleted()
                .and(IdeaPostSpecification.withCategory(request.category()))
                .and(IdeaPostSpecification.withKeyword(request.keyword()));
        Sort sort = Sort.by(
                sortDir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC,
                sortBy
        );
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<IdeaPost> ideaPostList = ideaPostRepository.findAll(spec, pageable);
        return ideaPostList.map(ideaPost ->
                new IdeaPostSimpleResponse(
                        ideaPost.getId(),
                        ideaPost.getTitle(),
                        ideaPost.getThumbnailUrl(),
                        ideaPost.getCategory().displayName,
                        ideaPost.getSummary(),
                        ideaPost.getCreatedAt(),
                        ideaPost.getLikeCount(),
                        ideaPost.getCommentCount(),
                        ideaPost.getViewCount()
                )
        );
    }

    // 내 idea 목록 조회
    @Transactional(readOnly = true)
    public Page<IdeaPostSimpleResponse> getMyIdeaPostList(Long userId, Integer page, Integer size) {
        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<IdeaPost> ideaPostList = ideaPostRepository.findAllByUserId(userId, pageable);
        return ideaPostList.map(ideaPost ->
                new IdeaPostSimpleResponse(
                        ideaPost.getId(),
                        ideaPost.getTitle(),
                        ideaPost.getThumbnailUrl(),
                        ideaPost.getCategory().displayName,
                        ideaPost.getSummary(),
                        ideaPost.getCreatedAt(),
                        ideaPost.getLikeCount(),
                        ideaPost.getCommentCount(),
                        ideaPost.getViewCount()
                )
        );
    }

    @Transactional
    public IdeaPostDetailResponse getIdeaPostDetail(Long id) {
        IdeaPost ideaPost = ideaPostRepository.findById(id)
                .orElseThrow(() -> new IdeaPostNotFound(id));
        // 조회수 증가
        ideaPost.increaseViewCount();
        return new IdeaPostDetailResponse(ideaPost);
    }

    @Transactional(readOnly = true)
    public IdeaPost validateIdeaPost(Long id) {
        return ideaPostRepository.findById(id)
                .orElseThrow(() -> new IdeaPostNotFound(id));
    }

    @Transactional
    public void removeIdeaPost(Long userId, Long ideaPostId) {
        IdeaPost ideaPost = validateIdeaPost(ideaPostId);
        if (!Objects.equals(ideaPost.getUser().getId(), userId)) {
            // 유저 본인이 아니면 권한 없음 에러 처리
            throw new UserAuthorizationException("user(" + userId + ")is not authorized to delete this idea post(" + ideaPostId + ")");
        }
        ideaPost.markAsDeleted();
        for (IdeaAttachment attachment: ideaPost.getAttachments()) {
            attachment.markAsDeleted();
        }
        // TODO: 업로드된 파일 삭제 처리 -> batch
//        IdeaPost ideaPost = validateIdeaPost(ideaPostId);
//
//        // 삭제할 파일 url list 추출
//        List<String> fileUrls = ideaPost.getAttachments().stream()
//                .map(IdeaAttachment::getFileUrl)
//                .toList();
//        // idea post 삭제
//        if (Objects.equals(ideaPost.getUser().getId(), userId)) {
//            ideaPostRepository.delete(ideaPost);
//            // 업로드된 파일 삭제
//            fileUploadService.removeFile(fileUrls);
//        }
//        // 유저 본인이 아니면 권한 없음 에러 처리
//        throw new UserAuthorizationException("user(" + userId + ")is not authorized to delete this idea post(" + ideaPostId + ")");
    }


    @Transactional
    public void editIdeaPost(Long userId, Long ideaPostId, IdeaPostEditRequest editRequest, List<MultipartFile> files) {

        IdeaPost ideaPost = validateIdeaPost(ideaPostId);
        if (!Objects.equals(ideaPost.getUser().getId(), userId)) {
            // 유저 본인이 아니면 권한 없음 에러 처리
            throw new UserAuthorizationException("user(" + userId + ")is not authorized to edit this idea post(" + ideaPostId + ")");
        }
        ideaPost.edit(editRequest);
        for (IdeaAttachment ideaAttachment: ideaPost.getAttachments()) {
            // attachment 설명 수정 처리
            Long attachmentId = ideaAttachment.getId();
            for (IdeaPostEditAttachment editAttachment : editRequest.attachments()) {
                if (attachmentId.equals(editAttachment.id())) {
                    ideaAttachment.editDescription(editAttachment.description());
                    break;
                }
            }
        }
        // attachment 삭제 처리
        List<IdeaAttachment> attachmentsToDelete = ideaAttachmentRepository.findIdsToDelete(ideaPostId, editRequest.getAttachmentIds());
        for (IdeaAttachment attachment: attachmentsToDelete) {
            String thumbnail = ideaPost.getThumbnailUrl();
            if (thumbnail != null && thumbnail.equals(attachment.getFileUrl())) {
                // 썸네일이 삭제되는 attachment 인 경우 썸네일 초기화
                ideaPost.setThumbnailUrl(null);
            }
            attachment.markAsDeleted();
        }
        if (ideaPost.getThumbnailUrl() == null && !ideaPost.getAttachments().isEmpty()) {
            // 썸네일이 없는 경우, 남아있는 attachment 중 첫번째로 썸네일 설정
            ideaPost.setThumbnailUrl(ideaPost.getAttachments().get(0).getFileUrl());
        }

//        List<Long> attachmentIdsToDelete = attachmentsToDelete.stream().map(IdeaAttachment::getId).toList();
//        ideaAttachmentRepository.deleteByIdIn(attachmentIdsToDelete);
        // TODO: 삭제된 attachment 파일도 GCS 에서 삭제 처리 -> batch
//        List<String> attachmentFileUrlsToDelete = attachmentsToDelete.stream()
//                .map(IdeaAttachment::getFileUrl)
//                .toList();
//        fileUploadService.removeFile(attachmentFileUrlsToDelete);
        // 새로운 파일 업로드 처리
        List<IdeaPostEditAttachmentMetadata> fileMetadatas = editRequest.fileMetadatas();
        if (files != null && !files.isEmpty()) {
            List<String> fileUrls = fileUploadService.uploadFiles(files);
            // idea attachments 저장
            for (int i = 0; i < files.size(); i++) {
                String description = fileMetadatas.get(i).description();
                MultipartFile file = files.get(i);
                ideaAttachmentRepository.save(IdeaAttachment.builder()
                        .fileUrl(fileUrls.get(i))
                        .fileName(file.getOriginalFilename())
                        .fileType(file.getContentType())
                        .description(description)
                        .ideaPost(ideaPost)
                        .build()
                );
            }
        }

    }

    @Transactional(readOnly = true)
    public List<IdeaPostSimpleResponse> getUserIdeaPostList(Long userId) {
        List<IdeaPost> ideaPostList = ideaPostRepository.findAllByUserId(userId);
        return ideaPostList.stream().map(IdeaPostSimpleResponse::new).toList();
    }

//    @Transactional(readOnly = true)
    public List<SimilarIdeaPostResponse> getSimilarIdeaPostList(Long id) {

        return ideaPostRepository.findAllSimilar(id, 3);
    }
}
