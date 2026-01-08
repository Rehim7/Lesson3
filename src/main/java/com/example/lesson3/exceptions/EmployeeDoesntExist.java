package com.example.lesson3.exceptions;

public class EmployeeDoesntExist extends RuntimeException {
    public EmployeeDoesntExist(String message) {
        super(message);
    }
}
