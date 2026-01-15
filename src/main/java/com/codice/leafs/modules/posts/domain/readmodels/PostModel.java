package com.codice.leafs.modules.posts.domain.readmodels;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

public class PostModel implements Serializable {

    private UUID id;
    private String content;
    private UUID authorId;
    private String authorName;
    private String authorUsername;
    private LocalDateTime createdAt;

    public PostModel(UUID id, String content, UUID authorId, String authorName, String authorUsername, LocalDateTime createdAt) {
        this.id = id;
        this.content = content;
        this.authorId = authorId;
        this.authorName = authorName;
        this.authorUsername = authorUsername;
        this.createdAt = createdAt;
    }

    public PostModel() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public UUID getAuthorId() {
        return authorId;
    }

    public void setAuthorId(UUID authorId) {
        this.authorId = authorId;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getAuthorUsername() {
        return authorUsername;
    }

    public void setAuthorUsername(String authorUsername) {
        this.authorUsername = authorUsername;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
