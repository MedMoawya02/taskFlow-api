package com.taskflow.taskflow_api.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resource, String field, Object value) {
        super(resource + " introuvable avec " + field + " = " + value);
    }
}