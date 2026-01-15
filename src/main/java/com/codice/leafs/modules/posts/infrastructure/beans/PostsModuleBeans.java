package com.codice.leafs.modules.posts.infrastructure.beans;

import com.codice.leafs.modules.posts.application.invokers.CommandInvoker;
import com.codice.leafs.modules.posts.application.services.PostsService;
import com.codice.leafs.modules.posts.domain.repositories.IPostsRepository;
import com.codice.leafs.modules.posts.domain.services.IPostsService;
import com.codice.leafs.modules.posts.infrastructure.db.adapters.PostsRepositoryAdapter;
import com.codice.leafs.modules.posts.infrastructure.db.mappers.PostEntityMapper;
import com.codice.leafs.modules.posts.infrastructure.db.repositories.PostsRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PostsModuleBeans {

    @Bean
    CommandInvoker commandInvoker() {
        return new CommandInvoker();
    }

    @Bean
    IPostsRepository postsRepositoryAdapter(PostsRepository postsRepository, PostEntityMapper postEntityMapper) {
        return new PostsRepositoryAdapter(postsRepository, postEntityMapper);
    }

    @Bean
    IPostsService postsService(CommandInvoker commandInvoker, IPostsRepository postsRepository) {
        return new PostsService(commandInvoker, postsRepository);
    }

}
