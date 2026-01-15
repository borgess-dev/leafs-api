package com.codice.leafs.modules.posts.domain.services;

import com.codice.leafs.modules.posts.domain.entities.Post;
import com.codice.leafs.modules.posts.domain.readmodels.PostModel;

import java.util.List;
import java.util.UUID;

public interface IPostsService {

    Post save(Post post);

    PostModel findById(UUID id);

    List<PostModel> findAll();

}
