package com.kth.softlaunchers.repository.idea;

import com.kth.softlaunchers.entity.idea.IdeaAttachment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IdeaAttachmentRepository extends JpaRepository<IdeaAttachment, Long> {

    // 삭제할 attachment ids 조회
    @Query("SELECT ia FROM IdeaAttachment ia WHERE ia.ideaPost.id = :ideaPostId AND ia.id NOT IN :attachmentIdsToKeep")
    List<IdeaAttachment> findIdsToDelete(@Param("ideaPostId") Long ideaPostId, @Param("attachmentIdsToKeep") List<Long> attachmentIdsToKeep);

    @Modifying
    @Query("DELETE FROM IdeaAttachment ia WHERE ia.id IN :ids")
    void deleteByIdIn(List<Long> ids);
}
