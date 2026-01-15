package com.codice.leafs.modules.authentication.application.services;

import com.codice.leafs.modules.authentication.application.commands.impl.FindByEmailCommand;
import com.codice.leafs.modules.authentication.application.commands.impl.FindByUsernameCommand;
import com.codice.leafs.modules.authentication.application.commands.impl.SignInCommand;
import com.codice.leafs.modules.authentication.application.commands.impl.SignUpCommand;
import com.codice.leafs.modules.authentication.application.invokers.UserCommandInvoker;
import com.codice.leafs.modules.authentication.domain.entities.User;
import com.codice.leafs.modules.authentication.domain.providers.IJwtProvider;
import com.codice.leafs.modules.authentication.domain.providers.IPasswordEncoder;
import com.codice.leafs.modules.authentication.domain.repositories.IUsersRepository;
import com.codice.leafs.modules.authentication.domain.services.IUsersService;

import java.util.HashMap;
import java.util.UUID;

public class UsersService implements IUsersService {

    private final UserCommandInvoker invoker;
    private final IUsersRepository usersRepository;
    private final IJwtProvider jwtProvider;
    private final IPasswordEncoder passwordEncoder;

    public UsersService(UserCommandInvoker invoker, IUsersRepository usersRepository, IJwtProvider jwtProvider, IPasswordEncoder passwordEncoder) {
        this.invoker = invoker;
        this.usersRepository = usersRepository;
        this.jwtProvider = jwtProvider;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User save(User user) {
        return (User) this.invoker.execute(new SignUpCommand(user, this.usersRepository, passwordEncoder));
    }

    @Override
    public HashMap<String, Object> signIn(String credential, String password) {
        return (HashMap<String, Object>) this.invoker.execute(new SignInCommand(credential, password, passwordEncoder, usersRepository, jwtProvider));
    }

    @Override
    public User findByUsername(String username) {
        return (User) this.invoker.execute(new FindByUsernameCommand(username, this.usersRepository));
    }

    @Override
    public User findByEmail(String email) {
        return (User) this.invoker.execute(new FindByEmailCommand(email, this.usersRepository));
    }

    @Override
    public User findById(UUID id) {
        return null;
    }

    @Override
    public User followUser() {
        return null;
    }

    @Override
    public void deleteAccount() {

    }
}
