package com.kth.softlaunchers.repository.idea;

import com.kth.softlaunchers.entity.idea.IdeaPost;
import com.kth.softlaunchers.entity.idea.IdeaRating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IdeaRatingRepository extends JpaRepository<IdeaRating, Long> {
    @Query("SELECT ir FROM IdeaRating ir WHERE ir.user.id = :userId AND ir.ideaPost.id = :ideaPostId")
    IdeaRating findByUserIdAndIdeaPostId(@Param("userId") Long userId, @Param("ideaPostId") Long ideaPostId);

    List<IdeaRating> findAllByIdeaPost(IdeaPost ideaPost);

}
