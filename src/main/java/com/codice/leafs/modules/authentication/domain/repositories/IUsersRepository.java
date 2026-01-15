package com.codice.leafs.modules.authentication.domain.repositories;

import com.codice.leafs.modules.authentication.domain.entities.User;
import com.codice.leafs.modules.core.domain.repositories.GenericRepository;

import java.util.Optional;
import java.util.UUID;

public interface IUsersRepository extends GenericRepository<User, UUID> {

    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);

    Optional<User> findByEmailOrUsername(String credential);

}
