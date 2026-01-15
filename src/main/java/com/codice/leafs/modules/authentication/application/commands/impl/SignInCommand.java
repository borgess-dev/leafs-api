package com.codice.leafs.modules.authentication.application.commands.impl;

import com.codice.leafs.modules.authentication.application.commands.UsersCommand;
import com.codice.leafs.modules.authentication.domain.entities.User;
import com.codice.leafs.modules.authentication.domain.exceptions.BadCredentialsException;
import com.codice.leafs.modules.authentication.domain.providers.IJwtProvider;
import com.codice.leafs.modules.authentication.domain.providers.IPasswordEncoder;
import com.codice.leafs.modules.authentication.domain.repositories.IUsersRepository;

import java.util.HashMap;

public class SignInCommand extends UsersCommand {

    private final String credential;
    private final String rawPassword;
    private final IPasswordEncoder passwordEncoder;
    private final IUsersRepository usersRepository;
    private final IJwtProvider jwtProvider;

    public SignInCommand(String credential, String rawPassword, IPasswordEncoder passwordEncoder, IUsersRepository usersRepository, IJwtProvider jwtProvider) {
        this.credential = credential;
        this.rawPassword = rawPassword;
        this.passwordEncoder = passwordEncoder;
        this.usersRepository = usersRepository;
        this.jwtProvider = jwtProvider;
    }

    @Override
    public Object execute() {
        User storedUser = this.usersRepository.findByEmailOrUsername(credential)
                .orElseThrow(() -> new BadCredentialsException());

        if(!this.passwordEncoder.matches(rawPassword, storedUser.getPassword())) {
            throw new BadCredentialsException();
        }

        HashMap<String, Object> signInData = new HashMap<>();
        String accessToken = this.jwtProvider.generateAccessToken(storedUser.getId());
        signInData.put("accessToken", accessToken);
        signInData.put("expiresAt", this.jwtProvider.getExpiration(accessToken));

        return signInData;
    }
}
