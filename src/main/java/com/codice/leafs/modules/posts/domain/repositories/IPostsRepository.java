package com.codice.leafs.modules.posts.domain.repositories;

import com.codice.leafs.modules.core.domain.repositories.GenericRepository;
import com.codice.leafs.modules.posts.domain.entities.Post;
import com.codice.leafs.modules.posts.domain.readmodels.PostModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IPostsRepository extends GenericRepository<Post, UUID> {

    List<PostModel> findAllPosts();

    Optional<PostModel> findPostById(UUID id);

    List<PostModel> findAllPostsByUser(String username);
}
