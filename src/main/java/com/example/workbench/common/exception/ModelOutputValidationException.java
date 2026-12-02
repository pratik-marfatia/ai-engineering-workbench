package com.example.workbench.common.exception;

public class ModelOutputValidationException extends RuntimeException {
    public ModelOutputValidationException(String message) { super(message); }

    public ModelOutputValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
