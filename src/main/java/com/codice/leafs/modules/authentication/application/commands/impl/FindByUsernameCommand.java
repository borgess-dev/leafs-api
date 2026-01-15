package com.codice.leafs.modules.authentication.application.commands.impl;

import com.codice.leafs.modules.authentication.application.commands.UsersCommand;
import com.codice.leafs.modules.authentication.domain.repositories.IUsersRepository;

public class FindByUsernameCommand extends UsersCommand {

    private final String username;
    private final IUsersRepository usersRepository;

    public FindByUsernameCommand(String username, IUsersRepository usersRepository) {
        this.username = username;
        this.usersRepository = usersRepository;
    }

    @Override
    public Object execute() {
        return this.usersRepository.findByUsername(this.username);
    }
}
