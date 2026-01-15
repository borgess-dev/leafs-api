package com.codice.leafs.modules.posts.application.commands.impl;

import com.codice.leafs.modules.core.domain.exceptions.NotFoundDataException;
import com.codice.leafs.modules.posts.application.commands.PostCommand;
import com.codice.leafs.modules.posts.domain.entities.Post;
import com.codice.leafs.modules.posts.domain.repositories.IPostsRepository;

import java.util.UUID;

public class FindPostCommand extends PostCommand {

    private final UUID id;
    private final IPostsRepository postsRepository;

    public FindPostCommand(UUID id, IPostsRepository postsRepository) {
        this.id = id;
        this.postsRepository = postsRepository;
    }

    @Override
    public Object execute() {
        return this.postsRepository.findPostById(id)
                .orElseThrow(() -> new NotFoundDataException("P001: O Post não foi encontrado"));
    }
}
