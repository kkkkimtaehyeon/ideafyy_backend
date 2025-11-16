package com.kth.softlaunchers.repository.idea;

import com.kth.softlaunchers.dto.idea.SimilarIdeaPostResponse;
import com.kth.softlaunchers.entity.idea.IdeaPost;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IdeaPostRepository extends JpaRepository<IdeaPost, Long>, JpaSpecificationExecutor<IdeaPost> {


    @Query("SELECT ip FROM IdeaPost ip WHERE ip.user.id = :userId AND ip.isDeleted IS NOT NULL ORDER BY ip.createdAt DESC ")
    Page<IdeaPost> findAllByUserId(@Param("userId") Long userId, Pageable pageable);

    @Query("SELECT ip FROM IdeaPost ip WHERE ip.user.id = :userId AND ip.isDeleted IS NOT NULL ORDER BY ip.createdAt DESC ")
    List<IdeaPost> findAllByUserId(@Param("userId") Long userId);

    @Query(value = """
            SELECT
                ip.id, ip.title, ip.summary,
                (ip.summary_embedding <=> target.summary_embedding) AS distance
            FROM idea_post ip
                     JOIN idea_post target ON target.id = :id
            WHERE ip.id <> :id
              AND ip.category = target.category -- 메타 데이터로 1차 필터링
              AND ip.summary_embedding IS NOT NULL
            ORDER BY distance
            LIMIT :limit;
            """, nativeQuery = true)
    List<SimilarIdeaPostResponse> findAllSimilar(@Param("id") Long id, @Param("limit") int limit);

}
