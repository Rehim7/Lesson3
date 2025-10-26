package com.example.lesson3.service;

import com.example.lesson3.dto.EmployeeRequest;
import com.example.lesson3.dto.EmployeeResponse;
import com.example.lesson3.model.Employee;
import com.example.lesson3.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private EmployeeRepository departmentRepository;

    public EmployeeService(EmployeeRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<EmployeeResponse> getAllEmployee() {
        return departmentRepository.findAll().stream().map(departmet -> new EmployeeResponse(
                departmet.getId(),
                departmet.getFullName(),
                departmet.getEmail(),
                departmet.getPosition(),
                departmet.getSalary()
        )).toList();
    }

    public EmployeeResponse getEmployeeById(Long id) {
        return departmentRepository.getEmployeeById(id);
    }

    public EmployeeResponse createEmployee(EmployeeRequest departmentRequest) {

        Employee department = new Employee();
        department.setFullName(departmentRequest.getFullName());
        department.setEmail(departmentRequest.getEmail());
        department.setPosition(departmentRequest.getPosition());
        department.setSalary(departmentRequest.getSalary());
        departmentRepository.save(department);

        EmployeeResponse departmentResponse = new EmployeeResponse();
        departmentResponse.setId(department.getId());
        departmentResponse.setEmail(department.getEmail());
        departmentResponse.setFullName(department.getFullName());
        departmentResponse.setSalary(department.getSalary());
        departmentResponse.setPosition(department.getPosition());
        return departmentResponse;
    }

    public void deleteEmployeeById(Long id) {
        departmentRepository.deleteById(id);
    }


    public EmployeeResponse updateEmployee(Long id, EmployeeRequest employeeRequest) {
        return null;
    }
}
