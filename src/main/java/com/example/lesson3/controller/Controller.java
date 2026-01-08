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
@RequestMapping("/companyManagement")
@RequiredArgsConstructor
public class Controller {

    private final DepartmentService departmentService;
    private final EmployeeService employeeService;

    @GetMapping("/getEmployeeByPosition")
    public ResponseEntity<List<EmployeeResponse>> getByPosition(@RequestParam String positionName) {
        return (ResponseEntity<List<EmployeeResponse>>) employeeService.getByPosition(positionName);
    }
    @PutMapping("/updateDepartmentById/{id}")
    public ResponseEntity<DepartmentResponse> updateEmployee(@PathVariable Long id,@RequestBody DepartmentRequest departmentRequest) {
        DepartmentResponse departmentResponse = departmentService.updateDepartment(id, departmentRequest);
        return new ResponseEntity<>(departmentResponse, HttpStatus.OK);
    }

    

    @PutMapping("/updateEmployeeById/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable Long id,@RequestBody EmployeeRequest employeeRequest) {
        EmployeeResponse employeeResponse = employeeService.updateEmployee(id, employeeRequest);
        return new ResponseEntity<>(employeeResponse, HttpStatus.OK);
    }


    @GetMapping("/findDepartmentById/{id}")
    public DepartmentResponse findDepartmentById(@PathVariable Long id) {
        return departmentService.getDepartmentById(id);
    }

    @GetMapping("/findEmployeeById/{id}")
    public EmployeeResponse findEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }



    @GetMapping("/getAllDepartments")
    public List<DepartmentResponse> getDepartments() {
        return departmentService.getAllDepartments();
    }


    @GetMapping("/getAllEmployees")
    public List<EmployeeResponse> getEmployees() {
        return employeeService.getAllEmployee();
    }

    @PostMapping("/createDepartment")
    public DepartmentResponse createDepartment(@RequestBody DepartmentRequest departmentRequest) {
        return departmentService.createDepartment(departmentRequest);
    }


    @PostMapping("/createEmployee")
    public EmployeeResponse createEmployee(@RequestBody EmployeeRequest departmentRequest) {
        return employeeService.createEmployee(departmentRequest);
    }

    @DeleteMapping("/deleteDepartmentById/{id}")
    public void deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartmentById(id);
    }

    @DeleteMapping("/deleteEmployeeById/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployeeById(id);
    }


}
