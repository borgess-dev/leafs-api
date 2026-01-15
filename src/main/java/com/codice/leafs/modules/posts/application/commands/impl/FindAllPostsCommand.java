package com.codice.leafs.modules.posts.application.commands.impl;

import com.codice.leafs.modules.posts.application.commands.PostCommand;
import com.codice.leafs.modules.posts.domain.entities.Post;
import com.codice.leafs.modules.posts.domain.repositories.IPostsRepository;

public class FindAllPostsCommand extends PostCommand {

    private final IPostsRepository postsRepository;

    public FindAllPostsCommand(IPostsRepository postsRepository) {
        this.postsRepository = postsRepository;
    }

    @Override
    public Object execute() {
        return this.postsRepository.findAllPosts();
    }
}
