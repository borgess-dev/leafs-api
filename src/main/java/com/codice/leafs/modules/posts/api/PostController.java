package com.codice.leafs.modules.posts.api;

import com.codice.leafs.modules.posts.application.dtos.requests.CreatePostRequest;
import com.codice.leafs.modules.posts.application.dtos.responses.CreatePostResponse;
import com.codice.leafs.modules.posts.application.dtos.responses.FindPostResponse;
import com.codice.leafs.modules.posts.application.mappers.PostDTOMapper;
import com.codice.leafs.modules.posts.domain.entities.Post;
import com.codice.leafs.modules.posts.domain.readmodels.PostModel;
import com.codice.leafs.modules.posts.domain.services.IPostsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/posts")
public class PostController {

    private final IPostsService postsService;
    private final PostDTOMapper mapper;

    public PostController(IPostsService postsService, PostDTOMapper mapper) {
        this.postsService = postsService;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<CreatePostResponse> post(@Valid @RequestBody CreatePostRequest createPostRequest) {
        Post toStore = this.mapper.toDomain(createPostRequest);
        Post stored = this.postsService.save(toStore);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(this.mapper.toCreatePostResponse(stored));
    }

    @GetMapping("/all")
    public ResponseEntity<List<PostModel>> getAll() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(this.postsService.findAll());
    }
}
