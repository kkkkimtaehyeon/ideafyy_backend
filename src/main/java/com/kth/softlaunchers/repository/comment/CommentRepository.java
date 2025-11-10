package com.kth.softlaunchers.repository.comment;

import com.kth.softlaunchers.entity.comment.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    @Query("SELECT c FROM Comment c WHERE c.ideaPost.id = :ideaPostId AND c.isDeleted IS FALSE AND c.parentComment IS NULL ORDER BY c.createdAt DESC")
    List<Comment> findAllByIdeaPostId(@Param("ideaPostId") Long ideaPostId);

}
