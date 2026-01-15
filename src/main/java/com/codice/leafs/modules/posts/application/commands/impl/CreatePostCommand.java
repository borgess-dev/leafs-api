package com.codice.leafs.modules.posts.application.commands.impl;

import com.codice.leafs.modules.posts.application.commands.PostCommand;
import com.codice.leafs.modules.posts.domain.entities.Post;
import com.codice.leafs.modules.posts.domain.repositories.IPostsRepository;
import com.codice.leafs.modules.posts.domain.services.IPostsService;

public class CreatePostCommand extends PostCommand {

    private final Post post;
    private final IPostsRepository postsRepository;

    public CreatePostCommand(IPostsRepository postsRepository, Post post) {
        this.postsRepository = postsRepository;
        this.post = post;
    }

    @Override
    public Post execute() {
        return this.postsRepository.save(this.post);
    }
}
