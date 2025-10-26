package com.example.lesson3.controller;

import com.example.lesson3.dto.DepartmentRequest;
import com.example.lesson3.dto.DepartmentResponse;
import com.example.lesson3.dto.EmployeeRequest;
import com.example.lesson3.dto.EmployeeResponse;
import com.example.lesson3.model.Department;
import com.example.lesson3.service.DepartmentService;
import com.example.lesson3.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/dtotask")
@RequiredArgsConstructor
public class Controller {
    private final DepartmentService departmentService;
    private final EmployeeService employeeService;

    @PutMapping("/department/{id}")
    public ResponseEntity<DepartmentResponse> updateEmployee(@PathVariable Long id,@RequestBody DepartmentRequest departmentRequest) {
        DepartmentResponse departmentResponse = departmentService.updateEmployee(id, departmentRequest);
        return new ResponseEntity<>(departmentResponse, HttpStatus.OK);
    }


    @PutMapping("/employee/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable Long id,@RequestBody EmployeeRequest employeeRequest) {
        EmployeeResponse employeeResponse = employeeService.updateEmployee(id, employeeRequest);
        return new ResponseEntity<>(employeeResponse, HttpStatus.OK);
    }


    @GetMapping("/findByDepartment")
    public DepartmentResponse findByIdDepartment(@PathVariable Long departmentId) {
        return departmentService.getDepartmentById(departmentId);
    }

    @GetMapping("/findByEmployee")
    public EmployeeResponse findByIdEemployee(@PathVariable Long departmentId) {
        return employeeService.getEmployeeById(departmentId);
    }


    @GetMapping("/alldepartments")
    public List<DepartmentResponse> getDepartments() {
        return departmentService.getAllDepartments();
    }


    @GetMapping("/allemployees")
    public List<EmployeeResponse> getEmployees() {
        return employeeService.getAllEmployee();
    }

    @PostMapping("/createdepartment")
    public DepartmentResponse createDepartment(@RequestBody DepartmentRequest departmentRequest) {
        return departmentService.createDepartment(departmentRequest);
    }


    @PostMapping("/createemployee")
    public EmployeeResponse createEmployee(@RequestBody EmployeeRequest departmentRequest) {
        return employeeService.createEmployee(departmentRequest);
    }

    @DeleteMapping("/deleteDepartment")
    public void deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartmentById(id);
    }

    @DeleteMapping("/deleteEmployee")
    public void deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployeeById(id);
    }

















}
