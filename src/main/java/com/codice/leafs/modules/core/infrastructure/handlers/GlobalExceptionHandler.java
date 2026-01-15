package com.codice.leafs.modules.core.infrastructure.handlers;

import com.codice.leafs.modules.core.domain.exceptions.APIError;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = MethodArgumentNotValidException.class, produces = {"application/json"})
    public ResponseEntity<?> handleValidationException(MethodArgumentNotValidException methodArgumentNotValidException){

        List<ObjectError> objectErrorList = methodArgumentNotValidException.getAllErrors();

        List<String> errorsList = objectErrorList.stream().map(ObjectError::getDefaultMessage).toList();

        APIError errorMessage = new APIError(HttpStatus.BAD_REQUEST.value(), LocalDateTime.now(), errorsList);

        return new ResponseEntity<>(errorMessage, new HttpHeaders(), HttpStatusCode.valueOf(errorMessage.getHttpStatus()));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<APIError> handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {
        APIError apiError = new APIError(
                HttpStatus.BAD_REQUEST.value(),
                LocalDateTime.now(),
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIError> handleValidation(MethodArgumentNotValidException ex) {
        List<String> mensagens = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(this::formatMessage)
                .collect(Collectors.toList());

        APIError apiError = new APIError(
                HttpStatus.BAD_REQUEST.value(),
                LocalDateTime.now(),
                mensagens
        );
        return ResponseEntity.badRequest().body(apiError);
    }

    @ExceptionHandler(InvalidFormatException.class)
    public ResponseEntity<Object> handleInvalidFormat(InvalidFormatException ex) {
        String fieldName = ex.getPath().getFirst().getFieldName();
        String message = "Valor inválido para o campo '" + fieldName + "'";
        return ResponseEntity.badRequest().body(message);
    }

    private String formatMessage(FieldError error) {
        return String.format("%s (Field: %s)", error.getDefaultMessage(), error.getField());
    }

}
