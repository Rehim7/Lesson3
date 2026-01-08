package com.example.lesson3.service;

import com.example.lesson3.dto.EmployeeRequest;
import com.example.lesson3.dto.EmployeeResponse;
import com.example.lesson3.exceptions.EmployeeDoesntExist;
import com.example.lesson3.exceptions.EmployeeEmailAlreadyExist;
import com.example.lesson3.repository.DepartmentRepository;
import com.example.lesson3.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional
public class EmployeeServiceIntegrationTest {

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private EmployeeService employeeService;

    private EmployeeRequest employeeRequest;

    @BeforeEach
    public void setup() {
        employeeRepository.deleteAll();
        employeeRequest = new EmployeeRequest();
        employeeRequest.setEmail("men@gmail.com");
        employeeRequest.setPosition("Manager");
        employeeRequest.setFullName("Manager");
        employeeRequest.setSalary(10.0);
    }

    // create metodlari

    @Test
    void createEmployee_shouldCreateEmployee() {
        EmployeeResponse employeeResponse = employeeService.createEmployee(employeeRequest);

        assertThat(employeeResponse).isNotNull();
        assertThat(employeeResponse.getId()).isEqualTo(1L);
        assertThat(employeeResponse.getFullName()).isEqualTo("Manager");
        assertThat(employeeRepository.findById(employeeResponse.getId())).isPresent();
    }

    @Test
    void createEmployee_shouldThrowException_whenEmployeeExist(){
        EmployeeResponse employeeResponse = employeeService.createEmployee(employeeRequest);

        EmployeeRequest employeeRequest2 = new EmployeeRequest();
        employeeRequest2.setSalary(10.0);
        employeeRequest2.setFullName("Manager");
        employeeRequest2.setPosition("Manager");
        employeeRequest2.setEmail("men@gmail.com");

        assertThrows(EmployeeEmailAlreadyExist.class,() -> employeeService.createEmployee(employeeRequest2));
    }

    // ---------------------------------------------------------

    // getAll
    @Test
    void getAllEmployees_shouldReturnAllEmployees() {
        employeeService.createEmployee(employeeRequest);
        List<EmployeeResponse> allEmployee = employeeService.getAllEmployee();

        assertThat(allEmployee).isNotNull();
        assertThat(allEmployee.size()).isEqualTo(1);
        assertThat(allEmployee.get(0).getFullName()).isEqualTo("Manager");
    }
    // ----------------------------------------------------------

    // getEmployeeById metodlari
    @Test
    void getEmployeeById_shouldReturnEmployee() {
        EmployeeResponse employee1 = employeeService.createEmployee(employeeRequest);
        employeeService.getEmployeeById(1L);
        assertThat(employee1.getFullName()).isEqualTo("Manager");
        assertThat(employeeRepository.findById(1L)).isPresent();
        assertThat(employee1.getEmail()).isEqualTo("men@gmail.com");
    }

    @Test
    void getEmployeeById_shouldThrowException_whenEmployeeNotFound() {
           assertThrows(EmployeeDoesntExist.class,() -> employeeService.getEmployeeById(999L));
    }

    // -----------------------------------------------------------

    // delete metodari

    @Test
    void deleteEmployeeById_shouldDeleteEmployee() {
        EmployeeResponse employee = employeeService.createEmployee(employeeRequest);
        Long id = employee.getId();
        employeeService.deleteEmployeeById(id);
        assertThat(employeeRepository.findById(id)).isNotPresent();
    }

    @Test
    void deleteEmployeeById_shouldThrowException_whenEmployeeNotFound() {
        assertThrows(EmployeeDoesntExist.class,() -> employeeService.deleteEmployeeById(999L));
    }

    // ---------------------------------------------------------

    // update metodlari
    @Test
    void updateEmployeeById_shouldUpdateEmployee() {
        EmployeeResponse employee = employeeService.createEmployee(employeeRequest);

        EmployeeRequest employeeRequest2 = new EmployeeRequest();
        employeeRequest2.setFullName("Manager");
        employeeRequest2.setPosition("Manager");
        employeeRequest2.setSalary(10.0);
        employeeRequest2.setEmail(employee.getEmail());

        EmployeeResponse response = employeeService.updateEmployee(employee.getId(), employeeRequest2);
        assertThat(response.getFullName()).isEqualTo("Manager");
        assertThat(response).isNotNull();
        assertThat(response.getEmail()).isEqualTo(employee.getEmail());
    }
    @Test
    void updateEmployeeById_shouldThrowException_whenEmployeeNotFound() {
        assertThrows(EmployeeDoesntExist.class,
                () -> employeeService.updateEmployee(999L,employeeRequest));
    }

    // --------------------------------------------------------------


}


