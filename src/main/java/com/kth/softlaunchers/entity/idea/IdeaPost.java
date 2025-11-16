package com.kth.softlaunchers.entity.idea;

import com.kth.softlaunchers.dto.idea.IdeaPostEditRequest;
import com.kth.softlaunchers.entity.user.User;
import com.kth.softlaunchers.enums.idea.IdeaCategory;
import com.kth.softlaunchers.enums.idea.IdeaStage;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.*;
import org.hibernate.type.SqlTypes;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;

@NoArgsConstructor
@Getter
@Entity
@Where(clause = "is_deleted = false")
public class IdeaPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String summary;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private IdeaCategory category;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private IdeaStage stage;

    @Column(nullable = false)
    private String problem;

    @Column(nullable = false)
    private String solution;

    @Column(nullable = false)
    private String targetUser;

    @Column(nullable = false)
    private String feedback;

    @Column
    private String revenueModel;

    @Column
    private String techStacks;

    @Column
    private String alternatives;

    @Column
    private String keyMetrics;

    @Setter
    @Column(nullable = false)
    private String thumbnailUrl;

    @Column(nullable = false)
    private boolean isDeleted = false;

    @Column(columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private Map<String, String> urlMap;

    @Column(nullable = false)
    private int viewCount = 0;

    @Column(nullable = false)
    private int likeCount = 0;

    @Column(nullable = false)
    private int commentCount = 0;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @Column
    private ZonedDateTime updatedAt;

    @Setter
    @Column
    @JdbcTypeCode(SqlTypes.VECTOR)
    @Array(length = 3072)
    private float[] summaryEmbedding;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    @Where(clause = "is_deleted = false")
    @OneToMany(mappedBy = "ideaPost")
    private List<IdeaAttachment> attachments;

    @Builder
    public IdeaPost(Long id, String title, String summary, IdeaCategory category, IdeaStage stage, String problem, String solution, String targetUser, String feedback, String revenueModel, String techStacks, String alternatives, String keyMetrics, String thumbnailUrl, boolean isDeleted, Map<String, String> urlMap, int viewCount, int likeCount, int commentCount, ZonedDateTime createdAt, ZonedDateTime updatedAt, User user, List<IdeaAttachment> attachments) {
        this.id = id;
        this.title = title;
        this.summary = summary;
        this.category = category;
        this.stage = stage;
        this.problem = problem;
        this.solution = solution;
        this.targetUser = targetUser;
        this.feedback = feedback;
        this.revenueModel = revenueModel;
        this.techStacks = techStacks;
        this.alternatives = alternatives;
        this.keyMetrics = keyMetrics;
        this.thumbnailUrl = thumbnailUrl;
        this.isDeleted = isDeleted;
        this.urlMap = urlMap;
        this.viewCount = viewCount;
        this.likeCount = likeCount;
        this.commentCount = commentCount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.user = user;
        this.attachments = attachments;
    }


    public void increaseViewCount() {
        this.viewCount++;
    }

    public void increaseLikeCount() {
        this.likeCount++;
    }

    public void decreaseLikeCount() {
        this.likeCount--;
    }

    public void increaseCommentCount() {
        this.commentCount++;
    }

    public void edit(IdeaPostEditRequest request) {
        this.title = request.title();
        this.summary = request.summary();
        this.category = request.category();
        this.stage = request.stage();
        this.problem = request.problem();
        this.solution = request.solution();
        this.targetUser = request.targetUser();
        this.feedback = request.feedback();
        this.revenueModel = request.revenueModel();
        this.techStacks = request.techStacks();
        this.alternatives = request.alternatives();
        this.keyMetrics = request.keyMetrics();
        this.urlMap = request.urls();
        this.updatedAt = ZonedDateTime.now();
    }

    public void markAsDeleted() {
        this.isDeleted = true;
    }

    public void decreaseCommentCount() {
        this.commentCount--;
    }
}
