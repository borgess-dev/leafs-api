package com.codice.leafs.modules.authentication.application.commands.impl;

import com.codice.leafs.modules.authentication.application.commands.UsersCommand;
import com.codice.leafs.modules.authentication.domain.repositories.IUsersRepository;

public class FindByUsernameOrEmailCommand extends UsersCommand {

    private final String credential;
    private final IUsersRepository usersRepository;

    public FindByUsernameOrEmailCommand(String credential, IUsersRepository usersRepository) {
        this.credential = credential;
        this.usersRepository = usersRepository;
    }

    @Override
    public Object execute() {
        return this.usersRepository.findByEmailOrUsername(this.credential);
    }
}
