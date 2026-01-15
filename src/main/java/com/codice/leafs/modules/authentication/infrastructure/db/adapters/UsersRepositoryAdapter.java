package com.codice.leafs.modules.authentication.infrastructure.db.adapters;

import com.codice.leafs.modules.authentication.domain.entities.User;
import com.codice.leafs.modules.authentication.domain.repositories.IUsersRepository;
import com.codice.leafs.modules.authentication.infrastructure.db.entities.UserEntity;
import com.codice.leafs.modules.authentication.infrastructure.db.mappers.UserEntityMapper;
import com.codice.leafs.modules.authentication.infrastructure.db.repositories.UsersRepository;
import com.codice.leafs.modules.core.domain.exceptions.MethodNotImplementedException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class UsersRepositoryAdapter implements IUsersRepository {

    private final UsersRepository usersRepository;
    private final UserEntityMapper mapper;

    public UsersRepositoryAdapter(UsersRepository usersRepository, UserEntityMapper mapper) {
        this.usersRepository = usersRepository;
        this.mapper = mapper;
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return this.usersRepository.findByEmail(email)
                .map(this.mapper::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return this.usersRepository.findByUsername(username)
                .map(this.mapper::toDomain);
    }

    @Override
    public Optional<User> findByEmailOrUsername(String credential) {
        return this.usersRepository.findByUsernameOrEmail(credential)
                .map(this.mapper::toDomain);
    }

    @Override
    public User save(User object) {
        UserEntity entity = this.mapper.toEntity(object);
        return this.mapper.toDomain(
                this.usersRepository.save(entity)
        );
    }

    @Override
    public List<User> saveAll(List<User> objects) {
        throw new MethodNotImplementedException("O Método para salva lista de Usuários não foi implementada!");
    }

    @Override
    public List<User> findAll() {
        return this.usersRepository.findAll()
                .stream()
                .map(this.mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<User> findById(UUID id) {
        return this.usersRepository.findById(id)
                .map(this.mapper::toDomain);
    }
}
