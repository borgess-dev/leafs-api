package com.codice.leafs.modules.authentication.infrastructure.configuration;

import com.codice.leafs.modules.authentication.infrastructure.db.entities.UserEntity;
import com.codice.leafs.modules.authentication.infrastructure.db.repositories.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class LeafsSecurityAuditor implements AuditorAware<UserEntity> {

    @Autowired
    private UsersRepository userRepository;

    @Override
    public Optional<UserEntity> getCurrentAuditor() {

        return Optional.ofNullable(SecurityContextHolder.getContext())
                .map(SecurityContext::getAuthentication)
                .filter(Authentication::isAuthenticated)
                .map(Authentication::getPrincipal)
                .map(principal -> (UserEntity) principal);
    }
}
