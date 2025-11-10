package com.kth.softlaunchers.repository.idea;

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
}
