package com.codice.leafs.modules.authentication.infrastructure.db.mappers;

import com.codice.leafs.modules.authentication.domain.entities.User;
import com.codice.leafs.modules.authentication.infrastructure.db.entities.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserEntityMapper {

    UserEntityMapper INSTANCE = Mappers.getMapper(UserEntityMapper.class);

    User toDomain(UserEntity entity);

    UserEntity toEntity(User domain);

}
