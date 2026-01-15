package com.codice.leafs.modules.posts.infrastructure.db.mappers;

import com.codice.leafs.modules.posts.domain.entities.Post;
import com.codice.leafs.modules.posts.infrastructure.db.entities.PostEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PostEntityMapper {

    Post toDomain(PostEntity entity);

    PostEntity toEntity(Post post);

}
