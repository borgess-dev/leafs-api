package com.codice.leafs.modules.authentication.domain.exceptions;

public class UnavailableCredentialsException extends RuntimeException {
    public UnavailableCredentialsException(String message) {
        super(message);
    }
}
