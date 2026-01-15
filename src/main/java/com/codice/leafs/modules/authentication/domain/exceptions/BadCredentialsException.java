package com.codice.leafs.modules.authentication.domain.exceptions;

public class BadCredentialsException extends RuntimeException {
    public BadCredentialsException() {
        super("AUT003: As Credenciais são inválidas!");
    }
}
