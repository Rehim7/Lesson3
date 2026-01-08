package com.example.lesson3.exceptions;

public class DepartmentNameAlreadyExist extends RuntimeException {
    public DepartmentNameAlreadyExist(String message) {
        super(message);
    }
}
