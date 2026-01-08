package com.example.lesson3.exceptions;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler
    public DepartmentAlreadyExist handleException(DepartmentAlreadyExist e) {
        return new DepartmentAlreadyExist(e.getMessage());
    }

    @ExceptionHandler
    public DepartmentNotFound handleException(DepartmentNotFound e) {
        return new DepartmentNotFound(e.getMessage());
    }
    @ExceptionHandler
    public DepartmentNameAlreadyExist handleException(DepartmentNameAlreadyExist e) {
        return new DepartmentNameAlreadyExist(e.getMessage());
    }

    @ExceptionHandler
    public EmployeeEmailAlreadyExist handleException(EmployeeEmailAlreadyExist e) {
        return new EmployeeEmailAlreadyExist(e.getMessage());
    }

    @ExceptionHandler
    public EmployeeDoesntExist handleException(EmployeeDoesntExist e) {
        return new EmployeeDoesntExist(e.getMessage());
    }

}
