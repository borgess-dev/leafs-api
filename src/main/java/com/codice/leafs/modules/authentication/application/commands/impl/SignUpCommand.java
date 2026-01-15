package com.codice.leafs.modules.authentication.application.commands.impl;

import com.codice.leafs.modules.authentication.application.commands.UsersCommand;
import com.codice.leafs.modules.authentication.domain.entities.User;
import com.codice.leafs.modules.authentication.domain.exceptions.UnavailableCredentialsException;
import com.codice.leafs.modules.authentication.domain.providers.IPasswordEncoder;
import com.codice.leafs.modules.authentication.domain.repositories.IUsersRepository;

public class SignUpCommand extends UsersCommand {

    private final User user;
    private final IUsersRepository usersRepository;
    private final IPasswordEncoder passwordEncoder;

    public SignUpCommand(User user, IUsersRepository usersRepository, IPasswordEncoder passwordEncoder) {
        this.user = user;
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Object execute() {

        if(this.usersRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new UnavailableCredentialsException("AUT001: Este Nome de Usuário não está disponível!");
        }

        if(this.usersRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new UnavailableCredentialsException("AUT002: Este E-mail não está disponível!");
        }

        String password = user.getPassword();

        user.setPassword(this.passwordEncoder.encode(password));

        return this.usersRepository.save(this.user);
    }
}
