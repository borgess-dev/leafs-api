package com.codice.leafs.modules.authentication.infrastructure.providers;

import com.codice.leafs.modules.authentication.domain.providers.IPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordEncoderProvider implements IPasswordEncoder {

    private final PasswordEncoder passwordEncoderProvider;

    public PasswordEncoderProvider(PasswordEncoder passwordEncoderProvider) {
        this.passwordEncoderProvider = passwordEncoderProvider;
    }

    @Override
    public Boolean matches(String rawPassword, String encodedPassword) {
        return this.passwordEncoderProvider.matches(rawPassword, encodedPassword);
    }

    @Override
    public String encode(String rawPassword) {
        return this.passwordEncoderProvider.encode(rawPassword);
    }
}
