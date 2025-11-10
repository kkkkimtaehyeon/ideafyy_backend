package com.kth.softlaunchers.entity.idea;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.ZonedDateTime;

@NoArgsConstructor
@Getter
@Entity
public class IdeaAttachment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @Column(nullable = false)
    private String fileUrl;

    @Column(nullable = false)
    private String fileName;

    @Column(nullable = false)
    private String fileType;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private boolean isDeleted = false;

    @CreationTimestamp
    @Column(nullable = false)
    private ZonedDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    private IdeaPost ideaPost;


    @Builder
    public IdeaAttachment(Long id, String fileUrl, String fileName, String fileType, String description, boolean isDeleted, ZonedDateTime createdAt, IdeaPost ideaPost) {
        this.id = id;
        this.fileUrl = fileUrl;
        this.fileName = fileName;
        this.fileType = fileType;
        this.description = description;
        this.isDeleted = isDeleted;
        this.createdAt = createdAt;
        this.ideaPost = ideaPost;
    }

    public void editDescription(String description) {
        this.description = description;
    }

    public void markAsDeleted() {
        this.isDeleted = true;
    }
}
