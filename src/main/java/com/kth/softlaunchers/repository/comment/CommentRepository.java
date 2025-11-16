package com.kth.softlaunchers.repository.comment;

import com.kth.softlaunchers.dto.comment.CommentResponse2;
import com.kth.softlaunchers.entity.comment.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

//    @Query("SELECT new com.kth.softlaunchers.dto.comment.CommentResponse2(c.id, c.content, c.createdAt, c.updatedAt, c.parentComment.id, u.id, u.username, u.profileImageUrl) " +
//            "FROM Comment c " +
//            "INNER JOIN users u ON u.id = c.user.id " +
//            "WHERE c.ideaPost.id = :ideaPostId AND c.isDeleted IS FALSE ORDER BY c.createdAt ASC ")
//    List<CommentResponse2> findAllByIdeaPostId2(@Param("ideaPostId") Long ideaPostId);

    @Query("SELECT new com.kth.softlaunchers.dto.comment.CommentResponse2(c.id, c.content,c.isDeleted, c.createdAt, c.updatedAt, c.parentComment.id, u.id, u.username, u.profileImageUrl) " +
            "FROM Comment c " +
            "INNER JOIN users u ON u.id = c.user.id " +
            "WHERE c.ideaPost.id = :ideaPostId ORDER BY c.createdAt ASC ")
    List<CommentResponse2> findAllByIdeaPostId2(@Param("ideaPostId") Long ideaPostId);

}
