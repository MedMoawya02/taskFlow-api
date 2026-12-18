package com.taskflow.taskflow_api.exception;

public class EmailAlreadyUsedException extends RuntimeException {
    public EmailAlreadyUsedException(String email) {
        super("L'email est déjà utilisé : " + email);
    }
}
