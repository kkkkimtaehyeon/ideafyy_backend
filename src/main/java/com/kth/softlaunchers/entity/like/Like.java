package com.kth.softlaunchers.entity.like;

import com.kth.softlaunchers.entity.idea.IdeaPost;
import com.kth.softlaunchers.entity.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
@Entity
@Table(
        name = "likes",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"idea_post_id", "user_id"})
        }
)
public class Like {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private IdeaPost ideaPost;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    public Like(IdeaPost ideaPost, User user) {
        this.ideaPost = ideaPost;
        this.user = user;
    }
}
