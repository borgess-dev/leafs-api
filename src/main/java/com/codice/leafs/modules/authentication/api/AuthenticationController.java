package com.codice.leafs.modules.authentication.api;

import com.codice.leafs.modules.authentication.application.dtos.requests.CreateUserRequest;
import com.codice.leafs.modules.authentication.application.dtos.requests.SignInRequest;
import com.codice.leafs.modules.authentication.application.dtos.responses.SignInResponse;
import com.codice.leafs.modules.authentication.application.dtos.responses.CreateUserResponse;
import com.codice.leafs.modules.authentication.application.mappers.UserDTOMapper;
import com.codice.leafs.modules.authentication.domain.entities.User;
import com.codice.leafs.modules.authentication.domain.services.IUsersService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthenticationController {

    private final IUsersService usersService;
    private final UserDTOMapper mapper;

    public AuthenticationController(IUsersService usersService, UserDTOMapper mapper) {
        this.usersService = usersService;
        this.mapper = mapper;
    }

    @PostMapping("/signup")
    public ResponseEntity<CreateUserResponse> signUp(@Valid @RequestBody CreateUserRequest createUserRequest) {
        User toStore = this.mapper.toDomain(createUserRequest);
        User stored = this.usersService.save(toStore);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        this.mapper.toCreateUserResponse(stored)
                );
    }

    @PostMapping("/signin")
    public ResponseEntity<SignInResponse> signIn(@Valid @RequestBody SignInRequest signInRequest) {
        HashMap<String, Object> stored = this.usersService.signIn(signInRequest.login(), signInRequest.password());

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        new SignInResponse(
                                (String) stored.get("accessToken"),
                                (Long) stored.get("expiresAt")
                        )
                );
    }
}
