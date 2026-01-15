package com.codice.leafs.modules.posts.application.mappers;

import com.codice.leafs.modules.posts.application.dtos.requests.CreatePostRequest;
import com.codice.leafs.modules.posts.application.dtos.responses.CreatePostResponse;
import com.codice.leafs.modules.posts.application.dtos.responses.FindPostResponse;
import com.codice.leafs.modules.posts.application.dtos.responses.UpdatePostResponse;
import com.codice.leafs.modules.posts.domain.entities.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface PostDTOMapper {

    Post toDomain(CreatePostRequest createPostRequest);

    CreatePostResponse toCreatePostResponse(Post domain);

    FindPostResponse toFindPostResponse(Post domain);

    UpdatePostResponse toUpdatePostResponse(Post domain);

}
