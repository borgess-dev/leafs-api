package com.codice.leafs.modules.authentication.infrastructure.beans;

import com.auth0.jwt.JWTVerifier;
import com.codice.leafs.modules.authentication.application.commands.UsersCommand;
import com.codice.leafs.modules.authentication.application.invokers.UserCommandInvoker;
import com.codice.leafs.modules.authentication.application.services.UsersService;
import com.codice.leafs.modules.authentication.domain.providers.IJwtProvider;
import com.codice.leafs.modules.authentication.domain.providers.IPasswordEncoder;
import com.codice.leafs.modules.authentication.domain.repositories.IUsersRepository;
import com.codice.leafs.modules.authentication.domain.services.IUsersService;
import com.codice.leafs.modules.authentication.infrastructure.db.adapters.UsersRepositoryAdapter;
import com.codice.leafs.modules.authentication.infrastructure.db.mappers.UserEntityMapper;
import com.codice.leafs.modules.authentication.infrastructure.db.repositories.UsersRepository;
import com.codice.leafs.modules.authentication.infrastructure.providers.JwtProvider;
import com.codice.leafs.modules.authentication.infrastructure.providers.PasswordEncoderProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AuthenticationModuleBeans {

    @Bean
    UserCommandInvoker userCommandInvoker() {
        return new UserCommandInvoker();
    }

    @Bean
    IUsersRepository usersRepositoryAdapter(UsersRepository usersRepository, UserEntityMapper entityMapper) {
        return new UsersRepositoryAdapter(usersRepository, entityMapper);
    }

    @Bean
    IJwtProvider jwtProvider() {
        return new JwtProvider();
    }

    @Bean
    IPasswordEncoder passwordEncoderAdapter(PasswordEncoder encoder) {
        return new PasswordEncoderProvider(encoder);
    }

    @Bean
    IUsersService usersService(
            UserCommandInvoker userCommandInvoker,
            IUsersRepository usersRepository,
            IJwtProvider jwtProvider,
            IPasswordEncoder passwordEncoder) {
        return new UsersService(userCommandInvoker, usersRepository, jwtProvider, passwordEncoder);
    }

}
