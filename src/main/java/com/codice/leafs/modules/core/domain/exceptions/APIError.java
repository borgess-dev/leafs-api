package com.codice.leafs.modules.core.domain.exceptions;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

public class APIError implements Serializable {

    private Integer httpStatus;
    private LocalDateTime exceptionDateTime;
    private List<String> errors;

    public APIError(Integer httpStatus, LocalDateTime exceptionDateTime, List<String> errors) {
        this.httpStatus = httpStatus;
        this.exceptionDateTime = exceptionDateTime;
        this.errors = errors;
    }

    public APIError(Integer httpStatus, LocalDateTime exceptionDateTime, String errors) {
        this.httpStatus = httpStatus;
        this.errors = Collections.singletonList(errors);
        this.exceptionDateTime = exceptionDateTime;
    }

    public Integer getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(Integer httpStatus) {
        this.httpStatus = httpStatus;
    }

    public LocalDateTime getExceptionDateTime() {
        return exceptionDateTime;
    }

    public void setExceptionDateTime(LocalDateTime exceptionDateTime) {
        this.exceptionDateTime = exceptionDateTime;
    }

    public List<String> getErrors() {
        return errors;
    }

    public void setErrors(List<String> errors) {
        this.errors = errors;
    }

    @Override
    public String toString() {
        return "APIError{" +
                "httpStatus=" + httpStatus +
                ", exceptionDateTime=" + exceptionDateTime +
                ", errors=" + errors +
                '}';
    }

}
