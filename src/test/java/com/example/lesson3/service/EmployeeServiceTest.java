package com.example.lesson3.service;

import com.example.lesson3.dto.EmployeeRequest;
import com.example.lesson3.dto.EmployeeResponse;
import com.example.lesson3.exceptions.EmployeeDoesntExist;
import com.example.lesson3.exceptions.EmployeeEmailAlreadyExist;
import com.example.lesson3.model.Employee;
import com.example.lesson3.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;


    Employee employee = new Employee();
    EmployeeResponse response = new EmployeeResponse();
    EmployeeRequest  employeeRequest = new EmployeeRequest();
    @BeforeEach
    void setUp() {
        employee.setId(1L);
        employee.setPosition("Manager");
        employee.setFullName("Manager");
        employee.setSalary(23.0);
        employee.setEmail("manager@gmail.com");

        employeeRequest.setEmail("manager@gmail.com");
        employeeRequest.setFullName("Manager");
        employeeRequest.setPosition("Manager");
        employeeRequest.setSalary(23.0);

        response.setId(1L);
        response.setPosition("Manager");
        response.setFullName("Manager");
        response.setSalary(23.0);
        response.setEmail("manager@gmail.com");
    }

    // GetAll metodu
    @Test
    void getAllEmployees_shouldReturnAllEmployees() {
        Mockito.when(employeeRepository.findAll()).thenReturn(Arrays.asList(employee));

        List<EmployeeResponse> allEmployee = employeeService.getAllEmployee();

        assertNotNull(allEmployee);
//        assertEquals(1, allEmployee.size());
        assertEquals(response,allEmployee.get(0));
        Mockito.verify(employeeRepository,Mockito.times(1)).findAll();
    }

    // --------------------------------------------------------

    // getEmployeeById

    @Test
    void getEmployeeById_shouldReturnEmployee_whenEmployeeExists() {
        Mockito.when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        EmployeeResponse employeeResponse1 = employeeService.getEmployeeById(1L);
//        assertNotNull(employeeResponse1);
        assertEquals(response,employeeResponse1);
        Mockito.verify(employeeRepository,Mockito.times(1)).findById(1L);
    }


    @Test
    void getEmployeeById_shouldThrowException_whenEmployeeDoesNotExist() {
        Mockito.when(employeeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EmployeeDoesntExist.class,() ->  employeeService.getEmployeeById(1L));

        Mockito.verify(employeeRepository,Mockito.times(1)).findById(1L);
    }

    // ----------------------------------------------------------

    // create metodlari

    @Test
    void createEmployee_shouldCreateEmployee_whenEmployeeDoesntExist() {
        Mockito.when(employeeRepository.findByEmail("manager@gmail.com")).thenReturn(null);
        Mockito.when(employeeRepository.save(any(Employee.class))).thenReturn(employee);

        EmployeeResponse employee1 = employeeService.createEmployee(employeeRequest);

        assertNotNull(employee1);
        assertEquals(response,employee1);
        Mockito.verify(employeeRepository,Mockito.times(1)).save(employee);
        Mockito.verify(employeeRepository,Mockito.times(1)).findByEmail("manager@gmail.com");
    }

    @Test
    void createEmployee_shouldThrowException_whenEmployeeExists() {
        Mockito.when(employeeRepository.findByEmail("manager@gmail.com")).thenReturn(employee);

        assertThrows(EmployeeEmailAlreadyExist.class,() ->  employeeService.createEmployee(employeeRequest));
        Mockito.verify(employeeRepository,Mockito.times(1)).findByEmail("manager@gmail.com");
    }

    // ---------------------------------------------------------------

    // Delete metodlari

    @Test
    void deleteEmployee_shouldDeleteEmployee_whenEmployeeExists() {
        Mockito.when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        doNothing().when(employeeRepository).deleteById(1L);

        employeeService.deleteEmployeeById(1L);

        Mockito.verify(employeeRepository,Mockito.times(1)).deleteById(1L);
        Mockito.verify(employeeRepository,Mockito.times(1)).findById(1L);
    }

    @Test
    void deleteEmployee_shouldThrowException_whenEmployeeDoesNotExist() {
        Mockito.when(employeeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EmployeeDoesntExist.class,() ->  employeeService.deleteEmployeeById(1L));
        Mockito.verify(employeeRepository,Mockito.times(1)).findById(1L);
    }

    // ---------------------------------------------------------------

    // update metodlari

    @Test
    void updateEmployee_shouldUpdateEmployee_whenEmployeeExists() {
        Mockito.when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        Mockito.when(employeeRepository.save(any(Employee.class))).thenReturn(employee);

        EmployeeResponse employeeResponse = employeeService.updateEmployee(1L, employeeRequest);

        assertEquals(response,employeeResponse);
        assertNotNull(employeeResponse);
        Mockito.verify(employeeRepository,Mockito.times(1)).findById(1L);
        Mockito.verify(employeeRepository,Mockito.times(1)).save(employee);
    }

    @Test
    void updateEmployee_shouldThrowException_whenEmployeeDoesNotExist() {
        Mockito.when(employeeRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(EmployeeDoesntExist.class,() ->  employeeService.updateEmployee(1L, employeeRequest));
        Mockito.verify(employeeRepository,Mockito.times(1)).findById(1L);
    }

    // ---------------------------------------------------------------

}
