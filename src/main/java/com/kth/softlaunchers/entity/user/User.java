package com.kth.softlaunchers.entity.user;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.ZonedDateTime;

@NoArgsConstructor
@Getter
@Entity(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column
    private String introduction;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private ZonedDateTime createdAt;

    @Column
    private String profileImageUrl;

    @Column(nullable = false)
    private String password;

    @Builder
    public User(Long id, String username, String introduction, String email, ZonedDateTime createdAt, String profileImageUrl, String password) {
        this.id = id;
        this.username = username;
        this.introduction = introduction;
        this.email = email;
        this.createdAt = createdAt;
        this.profileImageUrl = profileImageUrl;
        this.password = password;
    }
}
