package com.example.lesson3.service;

import com.example.lesson3.dto.EmployeeRequest;
import com.example.lesson3.dto.EmployeeResponse;
import com.example.lesson3.exceptions.EmployeeDoesntExist;
import com.example.lesson3.exceptions.EmployeeEmailAlreadyExist;
import com.example.lesson3.model.Employee;
import com.example.lesson3.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<EmployeeResponse>
    getAllEmployee() {
        return employeeRepository.findAll().stream().map(employee -> new EmployeeResponse(
                employee.getId(),
                employee.getFullName(),
                employee.getEmail(),
                employee.getPosition(),
                employee.getSalary()
        )).toList();
    }
    public EmployeeResponse getEmployeeById(Long id) {
         Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeDoesntExist("Employee not found"));

          EmployeeResponse response = new EmployeeResponse();
        response.setId(employee.getId());
        response.setFullName(employee.getFullName());
        response.setPosition(employee.getPosition());
        response.setEmail(employee.getEmail());
        response.setSalary(employee.getSalary());

        return response;
    }

    public EmployeeResponse createEmployee(EmployeeRequest employeeRequest) {
        Employee byEmail = employeeRepository.findByEmail(employeeRequest.getEmail());
        if (byEmail != null) {
            throw new EmployeeEmailAlreadyExist("Employee with email " + employeeRequest.getEmail() + " already exist");
        }

        Employee employee = new Employee();
        employee.setFullName(employeeRequest.getFullName());
        employee.setEmail(employeeRequest.getEmail());
        employee.setPosition(employeeRequest.getPosition());
        employee.setSalary(employeeRequest.getSalary());
        employeeRepository.save(employee);

        EmployeeResponse employeeResponse = new EmployeeResponse();
        employeeResponse.setId(employee.getId());
        employeeResponse.setEmail(employee.getEmail());
        employeeResponse.setFullName(employee.getFullName());
        employeeResponse.setSalary(employee.getSalary());
        employeeResponse.setPosition(employee.getPosition());
        return employeeResponse;
    }

    public void deleteEmployeeById(Long id) {
        employeeRepository.findById(id).orElseThrow(() -> new EmployeeDoesntExist("Employee with id " + id + " doesnt exist"));
        employeeRepository.deleteById(id);
    }


    public EmployeeResponse updateEmployee(Long id, EmployeeRequest employeeRequest) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new EmployeeDoesntExist("Employee with id " + id + " doesn't exist"));
        employee.setFullName(employeeRequest.getFullName());
        employee.setEmail(employeeRequest.getEmail());
        employee.setPosition(employeeRequest.getPosition());
        employee.setSalary(employeeRequest.getSalary());
        employeeRepository.save(employee);
        EmployeeResponse employeeResponse = new EmployeeResponse();
        employeeResponse.setId(employee.getId());
        employeeResponse.setEmail(employee.getEmail());
        employeeResponse.setFullName(employee.getFullName());
        employeeResponse.setSalary(employee.getSalary());
        employeeResponse.setPosition(employee.getPosition());
        return employeeResponse;
    }

    public List<EmployeeResponse> getByPosition(String positionName){
        List<EmployeeResponse> list = employeeRepository.findAllByPosition(positionName).stream()
                .map(departmet -> new EmployeeResponse()).toList();
    return list;
    }

}
