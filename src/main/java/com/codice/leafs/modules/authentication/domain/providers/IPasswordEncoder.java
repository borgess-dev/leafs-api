package com.codice.leafs.modules.authentication.domain.providers;

public interface IPasswordEncoder {

    Boolean matches(String rawPassword, String encodedPassword);

    String encode(String rawPassword);

}
