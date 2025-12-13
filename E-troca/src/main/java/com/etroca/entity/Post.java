package com.etroca.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private String location;

    @Column(name = "image_url")
    private String imageUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_id", nullable = false)
    private User creator;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "post_interests", joinColumns = @JoinColumn(name = "post_id"))
    @Column(name = "user_id")
    private List<Long> interestedUserIds = new ArrayList<>();

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public void setCreator(User creator) {
        this.creator = creator;
    }

    public User getCreator() {
        return this.creator;
    }

    public List<Long> getInterestedUserIds() {
        return this.interestedUserIds;
    }

    public void setInterestedUserIds(List<Long> interestedIds) {
        this.interestedUserIds = interestedIds;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "post_interests",
        joinColumns = @JoinColumn(name = "post_id"),
        inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<User> interestedUsers = new ArrayList<>();

}
