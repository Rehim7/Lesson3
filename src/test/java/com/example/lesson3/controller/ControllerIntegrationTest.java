package com.example.lesson3.controller;

import com.example.lesson3.dto.EmployeeRequest;
import com.example.lesson3.model.Department;
import com.example.lesson3.repository.DepartmentRepository;
import com.example.lesson3.repository.EmployeeRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.BDDMockito;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;

import java.util.Collections;

import static net.bytebuddy.matcher.ElementMatchers.is;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@Transactional
public class ControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    private Department department;
    private EmployeeRequest employeeRequest;

    @BeforeEach
    void setUp() {
        employeeRepository.deleteAll();
        departmentRepository.deleteAll();

        department = new Department();
        department.setName("HR");
        department.setLocation("Main Office");
        department.setPhoneNumber("111222333");
        department = departmentRepository.save(department);

        employeeRequest = new EmployeeRequest();
        employeeRequest.setFullName("John Doe");
        employeeRequest.setPosition("Recruiter");
        employeeRequest.setEmail("john.doe@example.com");
        employeeRequest.setSalary(60000.0);
    }


    @Test
    void createEmployee_shouldReturnCreated() throws Exception{
        mockMvc.perform(post("/companyManagement/createEmployee")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employeeRequest)))
                .andExpect(status().isOk());
    }

    @Test
    void updateEmployee_shouldReturnUpdated() throws Exception{
        mockMvc.perform(put("/companyManagement/updateEmployeeById")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employeeRequest)))
                .andExpect(status().isOk());
    }

    @Test
    void getAllEmployees_shouldReturnAllEmployees() throws Exception{
        mockMvc.perform(get("/companyManagement/getAllEmployees"))
                .andExpect(status().isOk());
    }

    @Test
    void getEmployeeById_shouldReturnEmployee() throws Exception{
        mockMvc.perform(get("/companyManagement/getEmployeeById")
        ).andExpect(status().isOk());
    }
    @Test
    void deleteEmployeeById_shouldReturnDeleted() throws Exception{
        mockMvc.perform(delete("/companyManagement/deleteEmployeeById")
        ).andExpect(status().isOk());
    }

    @Test
    void createDepartment_shouldReturnDepartment() throws Exception{
        mockMvc.perform(post("/companyManagement/createDepartment")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(department)))
                .andExpect(status().isOk());
    }

    @Test
    void updateDepartment_shouldReturnUpdatedDepartment() throws Exception{
            mockMvc.perform(put("/companyManagement/updateDepartment")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(department)))
                    .andExpect(status().isOk());
    }

    @Test
    void getAllDepartments_shouldReturnDepartments() throws Exception{
        mockMvc.perform(get("/companyManagement/getAllDepartments"))
                .andExpect(status().isOk());
    }
    @Test
    void getDepartmentById_shouldReturnDepartment() throws Exception{
        mockMvc.perform(get("/companyManagement/getDepartmentById")
        ).andExpect(status().isOk());
    }

    @Test
    void deleteDepartmentById_shouldReturnNothing() throws Exception{
        mockMvc.perform(delete("/companyManagement/deleteDepartmentById")
        ).andExpect(status().isOk());
    }

}
