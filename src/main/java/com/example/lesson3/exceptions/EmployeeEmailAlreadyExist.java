package com.example.lesson3.exceptions;

public class EmployeeEmailAlreadyExist extends RuntimeException {
    public EmployeeEmailAlreadyExist(String message) {
        super(message);
    }
}
