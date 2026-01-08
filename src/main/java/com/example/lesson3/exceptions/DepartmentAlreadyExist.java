package com.example.lesson3.exceptions;

public class DepartmentAlreadyExist extends RuntimeException {
    public DepartmentAlreadyExist(String message) {
        super(message);
    }
}
