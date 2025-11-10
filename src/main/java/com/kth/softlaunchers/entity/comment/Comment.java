package com.kth.softlaunchers.entity.comment;

import com.kth.softlaunchers.entity.idea.IdeaPost;
import com.kth.softlaunchers.entity.user.User;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Getter
@Entity
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private boolean isDeleted;

    @CreationTimestamp
    @Column(nullable = false)
    private ZonedDateTime createdAt;

    @Column
    private ZonedDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private IdeaPost ideaPost;

    @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_comment_id")
    private Comment parentComment;

    @OrderBy("createdAt ASC")
    @OneToMany(mappedBy = "parentComment", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Comment> childComments = new ArrayList<>();

    public void addChildComment(Comment child) {
        child.setParentComment(this);
        this.childComments.add(child);
    }

    public void editContent(String content) {
        this.content = content;
        this.updatedAt = ZonedDateTime.now();
    }

    public void markAsDeleted() {
        this.isDeleted = true;
    }

    @Builder
    public Comment(Long id, String content, boolean isDeleted, ZonedDateTime createdAt, ZonedDateTime updatedAt,
                   User user, IdeaPost ideaPost, Comment parentComment, List<Comment> childComments) {
        this.id = id;
        this.content = content;
        this.isDeleted = isDeleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.user = user;
        this.ideaPost = ideaPost;
        this.parentComment = parentComment;
        this.childComments = childComments;
    }
}
