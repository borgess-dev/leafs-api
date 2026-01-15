package com.codice.leafs.modules.authentication.infrastructure.configuration;

import com.codice.leafs.modules.authentication.infrastructure.db.entities.UserEntity;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class JpaAuditingConfiguration {

    @Bean(name = "auditorProvider")
    public AuditorAware<UserEntity> auditorProvider() {
        return new LeafsSecurityAuditor();
    }
}
