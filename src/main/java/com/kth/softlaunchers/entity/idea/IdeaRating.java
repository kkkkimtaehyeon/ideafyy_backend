package com.kth.softlaunchers.entity.idea;

import com.kth.softlaunchers.entity.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
@Entity
@Table(
        name = "idea_rating",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"idea_post_id", "user_id"})
        }
)
public class IdeaRating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @Column(nullable = false)
    private Integer rating;

    @ManyToOne(fetch = FetchType.LAZY)
    private IdeaPost ideaPost;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    public void editRating(Integer rating) {
        this.rating = rating;
    }

    public IdeaRating(Integer rating, IdeaPost ideaPost, User user) {
        this.rating = rating;
        this.ideaPost = ideaPost;
        this.user = user;
    }
}
