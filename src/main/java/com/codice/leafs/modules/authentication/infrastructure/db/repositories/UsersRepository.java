package com.codice.leafs.modules.authentication.infrastructure.db.repositories;

import com.codice.leafs.modules.authentication.infrastructure.db.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UsersRepository extends JpaRepository<UserEntity, UUID> {

    @Query("""
           SELECT u
           FROM Users u
           WHERE u.username = :username AND u.isDeleted = FALSE 
           """)
    Optional<UserEntity> findByUsername(@Param("username") String username);

    @Query("""
           SELECT u
           FROM Users u
           WHERE u.email = :email AND u.isDeleted = FALSE 
           """)
    Optional<UserEntity> findByEmail(@Param("email") String email);

    @Query("""
           SELECT u
           FROM Users u
           WHERE (u.username = :credential OR u.email = :credential) AND u.isDeleted = FALSE 
           """)
    Optional<UserEntity> findByUsernameOrEmail(@Param("credential") String username);

}
