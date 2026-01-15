package com.codice.leafs.modules.posts.infrastructure.db.repositories;

import com.codice.leafs.modules.posts.domain.readmodels.PostModel;
import com.codice.leafs.modules.posts.infrastructure.db.entities.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PostsRepository extends JpaRepository<PostEntity, UUID> {

    @Query("""
        SELECT new com.codice.leafs.modules.posts.domain.readmodels.PostModel(
            p.id,
            p.content,
            a.id,
            a.name,
            a.username,
            p.createdAt
        )
        FROM Posts p
        JOIN p.author a
        WHERE p.isDeleted = FALSE
    """)
    List<PostModel> findAllPosts();

    @Query("""
        SELECT new com.codice.leafs.modules.posts.domain.readmodels.PostModel(
            p.id,
            p.content,
            a.id,
            a.name,
            a.username,
            p.createdAt
        )
        FROM Posts p
        JOIN p.author a
        WHERE p.isDeleted = FALSE AND p.id = :id
    """)
    Optional<PostModel> findPostById(@Param("id") UUID id);

    @Query("""
        SELECT new com.codice.leafs.modules.posts.domain.readmodels.PostModel(
            p.id,
            p.content,
            a.id,
            a.name,
            a.username,
            p.createdAt
        )
        FROM Posts p
        JOIN p.author a
        WHERE p.isDeleted = FALSE AND a.username = :username
    """)
    List<PostModel> findAllPostsByUsername(@Param("username") String username);

}
