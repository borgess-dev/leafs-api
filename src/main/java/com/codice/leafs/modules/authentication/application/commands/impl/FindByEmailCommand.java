package com.codice.leafs.modules.authentication.application.commands.impl;

import com.codice.leafs.modules.authentication.application.commands.UsersCommand;
import com.codice.leafs.modules.authentication.domain.repositories.IUsersRepository;

public class FindByEmailCommand extends UsersCommand {

    private final String email;
    private final IUsersRepository usersRepository;

    public FindByEmailCommand(String email, IUsersRepository usersRepository) {
        this.email = email;
        this.usersRepository = usersRepository;
    }

    @Override
    public Object execute() {
        return this.usersRepository.findByEmail(this.email);
    }
}
