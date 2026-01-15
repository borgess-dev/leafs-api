package com.codice.leafs.modules.posts.infrastructure.db.adapters;

import com.codice.leafs.modules.core.domain.exceptions.MethodNotImplementedException;
import com.codice.leafs.modules.posts.domain.entities.Post;
import com.codice.leafs.modules.posts.domain.readmodels.PostModel;
import com.codice.leafs.modules.posts.domain.repositories.IPostsRepository;
import com.codice.leafs.modules.posts.infrastructure.db.entities.PostEntity;
import com.codice.leafs.modules.posts.infrastructure.db.mappers.PostEntityMapper;
import com.codice.leafs.modules.posts.infrastructure.db.repositories.PostsRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class PostsRepositoryAdapter implements IPostsRepository {

    private final PostsRepository postsRepository;
    private final PostEntityMapper postEntityMapper;

    public PostsRepositoryAdapter(PostsRepository postsRepository, PostEntityMapper postEntityMapper) {
        this.postsRepository = postsRepository;
        this.postEntityMapper = postEntityMapper;
    }

    @Override
    public Post save(Post object) {
        PostEntity entity = this.postEntityMapper.toEntity(object);
        return this.postEntityMapper.toDomain(
                this.postsRepository.save(entity)
        );
    }

    @Override
    public List<Post> saveAll(List<Post> objects) {
        throw new MethodNotImplementedException("A função de salvar listas não foi implementada para os posts!");
    }

    @Override
    public List<Post> findAll() {
        return List.of();
    }

    @Override
    public Optional<Post> findById(UUID id) {
        return Optional.empty();
    }

    @Override
    public List<PostModel> findAllPosts() {
        return this.postsRepository.findAllPosts();
    }

    @Override
    public Optional<PostModel> findPostById(UUID id) {
        return this.postsRepository.findPostById(id);
    }

    @Override
    public List<PostModel> findAllPostsByUser(String username) {
        return this.postsRepository.findAllPostsByUsername(username);
    }
}
