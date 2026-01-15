package com.codice.leafs.modules.posts.infrastructure.db.entities;

import com.codice.leafs.modules.authentication.infrastructure.db.entities.UserEntity;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity(
        name = "Posts"
)
@Table(
        name = "posts"
)
@EntityListeners(AuditingEntityListener.class)
public class PostEntity implements Serializable {

    @Id
    @UuidGenerator
    @GeneratedValue
    @Column(
            name = "id",
            columnDefinition = "BINARY(16)"
    )
    private UUID id;

    @Column(
            name = "content",
            length = 512,
            nullable = false
    )
    private String content;

    @CreatedBy
    @ManyToOne
    @JoinColumn(
            name = "author",
            nullable = false
    )
    private UserEntity author;

    @Column(
            name = "is_deleted",
            nullable = false
    )
    private Boolean isDeleted;

    @CreationTimestamp
    @Column(
            name = "created_at",
            updatable = false
    )
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(
            name = "updated_at"
    )
    private LocalDateTime updatedAt;

    public PostEntity(UUID id, String content, UserEntity author, Boolean isDeleted, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.content = content;
        this.author = author;
        this.isDeleted = isDeleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public PostEntity(String content, UserEntity author, Boolean isDeleted, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.content = content;
        this.author = author;
        this.isDeleted = isDeleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public PostEntity(UUID id) {
        this.id = id;
    }

    public PostEntity() {
    }

    @PrePersist
    public void prePersistPost() {
        this.isDeleted = false;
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

    public Boolean getDeleted() {
        return isDeleted;
    }

    public void setDeleted(Boolean deleted) {
        isDeleted = deleted;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public UserEntity getAuthor() {
        return author;
    }

    public void setAuthor(UserEntity author) {
        this.author = author;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PostEntity that)) return false;
        return Objects.equals(id, that.id) && Objects.equals(content, that.content) && Objects.equals(isDeleted, that.isDeleted) && Objects.equals(createdAt, that.createdAt) && Objects.equals(updatedAt, that.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, content, isDeleted, createdAt, updatedAt);
    }

    @Override
    public String toString() {
        return "PostEntity{" +
                "id=" + id +
                ", content='" + content + '\'' +
                ", isDeleted=" + isDeleted +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
