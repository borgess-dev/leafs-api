package com.codice.leafs.modules.authentication.domain.services;

import com.codice.leafs.modules.authentication.domain.entities.User;

import java.util.HashMap;
import java.util.UUID;

public interface IUsersService {

    User save(User user);

    HashMap<String, Object> signIn(String credential, String password);

    User findByUsername(String username);

    User findByEmail(String email);

    User findById(UUID id);

    User followUser();

    void deleteAccount();

}
