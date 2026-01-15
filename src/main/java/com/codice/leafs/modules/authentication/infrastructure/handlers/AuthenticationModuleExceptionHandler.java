package com.codice.leafs.modules.authentication.infrastructure.handlers;

import com.codice.leafs.modules.authentication.domain.exceptions.BadCredentialsException;
import com.codice.leafs.modules.authentication.domain.exceptions.UnavailableCredentialsException;
import com.codice.leafs.modules.core.domain.exceptions.APIError;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice(basePackages = {"com.codice.leafs.modules.authentication.api"})
public class AuthenticationModuleExceptionHandler {

    @ExceptionHandler(value = BadCredentialsException.class)
    public ResponseEntity<APIError> invalidPlanNameExceptionHandler(BadCredentialsException ex) {
        APIError errorMessage = new APIError(HttpStatus.UNAUTHORIZED.value(), LocalDateTime.now(), ex.getMessage());
        return new ResponseEntity<>(errorMessage, new HttpHeaders(), errorMessage.getHttpStatus());
    }

    @ExceptionHandler(value = UnavailableCredentialsException.class)
    public ResponseEntity<APIError> unavailableCredentialsExceptionHandler(UnavailableCredentialsException ex) {
        APIError errorMessage = new APIError(HttpStatus.CONFLICT.value(), LocalDateTime.now(), ex.getMessage());
        return new ResponseEntity<>(errorMessage, new HttpHeaders(), errorMessage.getHttpStatus());
    }
}
