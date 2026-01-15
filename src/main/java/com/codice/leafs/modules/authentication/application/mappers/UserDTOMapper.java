package com.codice.leafs.modules.authentication.application.mappers;

import com.codice.leafs.modules.authentication.application.dtos.requests.CreateUserRequest;
import com.codice.leafs.modules.authentication.application.dtos.requests.SignInRequest;
import com.codice.leafs.modules.authentication.application.dtos.responses.CreateUserResponse;
import com.codice.leafs.modules.authentication.application.dtos.responses.FindUserResponse;
import com.codice.leafs.modules.authentication.application.dtos.responses.UpdateUserResponse;
import com.codice.leafs.modules.authentication.domain.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserDTOMapper {

    User toDomain(CreateUserRequest createUserRequest);

    User toDomain(SignInRequest signInRequest);

    CreateUserResponse toCreateUserResponse(User domain);

    UpdateUserResponse toUpdateUserResponse(User domain);

    FindUserResponse toFindUserResponse(User domain);

}
