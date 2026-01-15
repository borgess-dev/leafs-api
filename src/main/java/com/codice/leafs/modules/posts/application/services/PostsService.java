package com.codice.leafs.modules.posts.application.services;

import com.codice.leafs.modules.posts.application.commands.impl.CreatePostCommand;
import com.codice.leafs.modules.posts.application.commands.impl.FindAllPostsCommand;
import com.codice.leafs.modules.posts.application.commands.impl.FindPostCommand;
import com.codice.leafs.modules.posts.application.invokers.CommandInvoker;
import com.codice.leafs.modules.posts.domain.entities.Post;
import com.codice.leafs.modules.posts.domain.readmodels.PostModel;
import com.codice.leafs.modules.posts.domain.repositories.IPostsRepository;
import com.codice.leafs.modules.posts.domain.services.IPostsService;

import java.util.List;
import java.util.UUID;

public class PostsService implements IPostsService {

    private final CommandInvoker commandInvoker;
    private final IPostsRepository postsRepository;

    public PostsService(CommandInvoker commandInvoker, IPostsRepository postsRepository) {
        this.commandInvoker = commandInvoker;
        this.postsRepository = postsRepository;
    }

    @Override
    public Post save(Post post) {
        return (Post) this.commandInvoker.execute(new CreatePostCommand(this.postsRepository, post));
    }

    @Override
    public PostModel findById(UUID id) {
        return (PostModel) this.commandInvoker.execute(new FindPostCommand(id, this.postsRepository));
    }

    @Override
    public List<PostModel> findAll() {
        return (List<PostModel>) this.commandInvoker.execute(new FindAllPostsCommand(this.postsRepository));
    }
}
