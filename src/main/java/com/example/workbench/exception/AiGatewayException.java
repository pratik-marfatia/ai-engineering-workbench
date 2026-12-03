package com.example.workbench.exception;

public class AiGatewayException extends RuntimeException {

    public AiGatewayException(
            String message, Throwable cause) {

        super(message, cause);
    }
}