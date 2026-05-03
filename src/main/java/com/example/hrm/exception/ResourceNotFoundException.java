package com.example.hrm.exception;

// Кастомное исключение для обработки ошибок 404 Not Found
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}