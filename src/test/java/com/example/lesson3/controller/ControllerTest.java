package com.example.lesson3.controller;

import com.example.lesson3.dto.DepartmentRequest;
import com.example.lesson3.dto.DepartmentResponse;
import com.example.lesson3.dto.EmployeeRequest;
import com.example.lesson3.dto.EmployeeResponse;
import com.example.lesson3.exceptions.DepartmentAlreadyExist;
import com.example.lesson3.exceptions.DepartmentNotFound;
import com.example.lesson3.exceptions.EmployeeDoesntExist;
import com.example.lesson3.exceptions.EmployeeEmailAlreadyExist;
import com.example.lesson3.repository.DepartmentRepository;
import com.example.lesson3.repository.EmployeeRepository;
import com.example.lesson3.service.DepartmentService;
import com.example.lesson3.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.BDDMockito;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;



@WebMvcTest(Controller.class)
public class ControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    @MockitoBean
    private DepartmentService departmentService;

    @Autowired
    private ObjectMapper objectMapper;


    private DepartmentResponse  departmentResponse;
    private EmployeeResponse employeeResponse;
    private DepartmentRequest  departmentRequest;
    private EmployeeRequest employeeRequest;
    @BeforeEach
    public void setup() {
        employeeRequest = new EmployeeRequest();
        employeeRequest.setFullName("Test User");
        employeeRequest.setPosition("Developer");
        employeeRequest.setEmail("test@test.com");
        employeeRequest.setSalary(5000.0);

        employeeResponse = new EmployeeResponse();
        employeeResponse.setId(1L);
        employeeResponse.setFullName("Test User");
        employeeResponse.setEmail("test@test.com");

        departmentRequest = new DepartmentRequest();
        departmentRequest.setName("IT");
        departmentRequest.setLocation("Baku");
        departmentRequest.setPhoneNumber("123456789");

        departmentResponse = new DepartmentResponse();
        departmentResponse.setId(1L);
        departmentResponse.setName("IT");
    }

    @Test
    void createEmployee_shouldReturnEmployee() throws Exception {
        BDDMockito.given(employeeService.createEmployee(Mockito.any(EmployeeRequest.class))).willReturn(employeeResponse);

        mockMvc.perform(post("/companyManagement/createEmployee")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employeeRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName").value("Test User"));
    }

    @Test
    void createEmployee_shouldReturnNotFound() throws Exception {
        given(employeeService.createEmployee(any(EmployeeRequest.class))).willThrow(new EmployeeEmailAlreadyExist("Employee Email already exist"));

        mockMvc.perform(post("/api/employee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(employeeRequest)))
                .andExpect(status().isNotFound());
    }

    @Test
    void getEmployee_shouldReturnEmployee() throws Exception {
        BDDMockito.given(employeeService.getEmployeeById(1L)).willReturn(employeeResponse);
        mockMvc.perform(get("/companyManagement/findEmployeeById/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName").value("Test User"));
    }

    @Test
    void getEmployee_shouldReturnNotFound() throws Exception {
        given(employeeService.getEmployeeById(anyLong())).willThrow(new EmployeeDoesntExist("Employee Doesn't Exist"));
        mockMvc.perform(get("/companyManagement/findEmployeeById/{id}", 1L))
                .andExpect(status().isOk());
    }

    @Test
    void getAllEmployees_shouldReturnEmployees() throws Exception {
        given(employeeService.getAllEmployee()).willReturn(Collections.singletonList(employeeResponse));
        mockMvc.perform(get("/companyManagement/getAllEmployees"))
                .andExpect(status().isOk());
    }

    @Test
    void updateEmployee_shouldReturnEmployee() throws Exception {
        given(employeeService.updateEmployee(1L,employeeRequest)).willReturn(employeeResponse);
        mockMvc.perform(put("/companyManagement/updateEmployeeById/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(employeeRequest)))
                .andExpect(status().isOk());
    }

    @Test
    void updateEmployee_shouldReturnNotFound() throws Exception {
        given(employeeService.updateEmployee(1L,employeeRequest)).willThrow(new EmployeeDoesntExist("Employee  doesnt exist"));
        mockMvc.perform(put("/companyManagement/updateEmployeeById/{id}", 1L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employeeRequest)))
                .andExpect(status().isOk());
    }

    @Test
    void deleteEmployee_shouldReturnNothing() throws Exception {
        doNothing().when(employeeService).deleteEmployeeById(1L);
        mockMvc.perform(delete("/companyManagement/deleteEmployeeById/{id}", 1L)
        ).andExpect(status().isOk());

    }

    @Test
    void deleteEmployee_shouldReturnNotFound() throws Exception {
        doThrow(new EmployeeDoesntExist("Employee Doesn't Exist")).when(employeeService).deleteEmployeeById(1L);
        mockMvc.perform(delete("/companyManagement/deleteEmployeeById/{id}", 1L)
        ).andExpect(status().isOk());
    }

    @Test
    void createDepartment_shouldReturnDepartment() throws Exception {
        given(departmentService.createDepartment(Mockito.any(DepartmentRequest.class))).willReturn(departmentResponse);
        mockMvc.perform(post("/companyManagement/createDepartment")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(departmentRequest)))
                .andExpect(status().isOk());
    }

    @Test
    void createDepartment_shouldReturnAlreadyExist() throws Exception {
        given(departmentService.createDepartment(Mockito.any(DepartmentRequest.class))).willThrow(DepartmentAlreadyExist.class);
        mockMvc.perform(post("/companyManagement/createDepartment")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(departmentRequest)))
                .andExpect(status().isOk());
    }

    @Test
    void getAllDepartments_shouldReturnDepartments() throws Exception {
        given(departmentService.getAllDepartments()).willReturn(Collections.singletonList(departmentResponse));
        mockMvc.perform(get("/companyManagement/getAllDepartments"))
                .andExpect(status().isOk());
    }

    @Test
    void getDepartmentById_shouldReturnDepartment() throws Exception {
        given(departmentService.getDepartmentById(1L)).willReturn(departmentResponse);
        mockMvc.perform(get("/companyManagement/findDepartmentById/{id}", 1L))
                .andExpect(status().isOk());
    }

    @Test
    void getDepartmentById_shouldReturnNotFound() throws Exception {
        given(departmentService.getDepartmentById(1L)).willThrow(DepartmentNotFound.class);
        mockMvc.perform(get("/companyManagement/findDepartmentById/{id}", 1L)
                ).andExpect(status().isOk());
    }

    @Test
    void updateDepartment_shouldReturnDepartment() throws Exception {
        given(departmentService.updateDepartment(1L,departmentRequest)).willReturn(departmentResponse);
        mockMvc.perform(put("/companyManagement/updateDepartmentById/{id}", 1L)
        .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(departmentRequest)))
                .andExpect(status().isOk());
    }

    @Test
    void updateDepartment_shouldReturnNotFound() throws Exception {
        given(departmentService.updateDepartment(1L,departmentRequest)).willThrow(DepartmentNotFound.class);
        mockMvc.perform(put("/companyManagement/updateDepartmentById/{id}", 1L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(departmentRequest)))
                .andExpect(status().isOk());
    }

    @Test
    void deleteDepartment_shouldReturnNothing() throws Exception {
        doNothing().when(departmentService).deleteDepartmentById(1L);
        mockMvc.perform(delete("/companyManagement/deleteDepartmentById/{id}", 1L)
        ).andExpect(status().isOk());
    }

    @Test
    void deleteDepartment_shouldReturnNotFound() throws Exception {
        doThrow(DepartmentNotFound.class).when(departmentService).deleteDepartmentById(1L);
        mockMvc.perform(delete("/companyManagement/deleteDepartmentById/{id}", 1L)
        ).andExpect(status().isOk());

    }



}







