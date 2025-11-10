package com.kth.softlaunchers.repository.like;

import com.kth.softlaunchers.dto.like.LikeResponse;
import com.kth.softlaunchers.entity.like.Like;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface LikeRepository extends JpaRepository<Like, Long> {

    @Query("SELECT l FROM Like l WHERE l.user.id = :userId AND l.ideaPost.id = :ideaPostId")
    Like findByUserIdAndIdeaPostId(@Param("userId") Long userId, @Param("ideaPostId") Long ideaPostId);

    @Query("SELECT new com.kth.softlaunchers.dto.like.LikeResponse(COUNT(l), SUM(CASE WHEN l.user.id = :userId THEN 1 ELSE 0 END)) " +
            "FROM Like l WHERE l.ideaPost.id = :ideaPostId")
    LikeResponse countAndIsUserLikedLikeByIdeaPostId(@Param("userId") Long userId, @Param("ideaPostId") Long ideaPostId);
}
