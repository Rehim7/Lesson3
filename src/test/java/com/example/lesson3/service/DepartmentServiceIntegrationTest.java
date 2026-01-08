package com.example.lesson3.service;

import com.example.lesson3.dto.DepartmentRequest;
import com.example.lesson3.dto.DepartmentResponse;
import com.example.lesson3.exceptions.DepartmentAlreadyExist;
import com.example.lesson3.exceptions.DepartmentNameAlreadyExist;
import com.example.lesson3.exceptions.DepartmentNotFound;
import com.example.lesson3.repository.DepartmentRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional
public class DepartmentServiceIntegrationTest {
    @Autowired
    private DepartmentService departmentService;
    @Autowired
    private DepartmentRepository departmentRepository;

    private DepartmentRequest departmentRequest;

    @BeforeEach
    public void setup() {
        departmentRepository.deleteAll();

        departmentRequest = new DepartmentRequest();
        departmentRequest.setName("Department1");
        departmentRequest.setLocation("Baku");
        departmentRequest.setPhoneNumber("123456789");
    }

    // create metodlari
    @Test
    void createDepartment_shouldCreateDepartment_whenDepartmentDoesntExist() {
        DepartmentResponse department = departmentService.createDepartment(departmentRequest);
        assertThat(department).isNotNull();
        assertThat(department.getName()).isEqualTo("Department1");
        assertThat(department.getId()).isEqualTo(1L);
        assertThat(departmentRepository.findById(1L)).isPresent();
    }

    @Test
    void createDepartment_shouldThrowException_whenDepartmentExists() {
        departmentService.createDepartment(departmentRequest);
        DepartmentResponse departmentResponse = new DepartmentResponse();
        departmentResponse.setName("Department1");
        departmentResponse.setLocation("Baku");
        departmentResponse.setPhoneNumber("123456789");

        assertThrows(DepartmentNameAlreadyExist.class,() -> departmentService.createDepartment(departmentRequest));
    }
    // ------------------------------------------------------

    // get metodlari
    @Test
    void getAllDepartments_shouldReturnAllDepartments_whenDepartmentExists() {
        departmentService.createDepartment(departmentRequest);
        List<DepartmentResponse> allDepartments = departmentService.getAllDepartments();
        assertThat(allDepartments).isNotNull();
        assertThat(allDepartments.size()).isEqualTo(1);
        assertThat(allDepartments.get(0).getName()).isEqualTo("Department1");
    }

    @Test
    void getDepartmentById_shouldReturnDepartment_whenDepartmentExists() {
        DepartmentResponse department = departmentService.createDepartment(departmentRequest);
        departmentService.getDepartmentById(1L);
        assertThat(department).isNotNull();
        assertThat(department.getName()).isEqualTo("Department1");
        assertThat(department.getId()).isEqualTo(1L);
    }
    @Test
    void getDepartmentById_shouldThrowException_whenDepartmentDoesntExist() {
        assertThrows(DepartmentNotFound.class,() -> departmentService.getDepartmentById(1L));
    }
    // ---------------------------------------------------------------

    // update metodlari
    @Test
    void updateDepartment_shouldUpdateDepartment_whenDepartmentExists() {
        departmentService.createDepartment(departmentRequest);
        DepartmentRequest departmentRequest2 = new DepartmentRequest();
        departmentRequest2.setName("Department1");
        departmentRequest2.setLocation("Baku");
        departmentRequest2.setPhoneNumber("123456789");

        DepartmentResponse departmentResponse = departmentService.updateDepartment(1L,departmentRequest2);
        assertThat(departmentResponse).isNotNull();
        assertThat(departmentResponse.getName()).isEqualTo("Department1");
        assertThat(departmentResponse.getId()).isEqualTo(1L);
    }

    @Test
    void updateDepartment_shouldThrowException_whenDepartmentDoesntExist() {
        assertThrows(DepartmentNotFound.class,() -> departmentService.updateDepartment(1L,departmentRequest));
    }
    // ----------------------------------------------------------------

    // delete metodlari
    @Test
    void deleteDepartment_shouldDeleteDepartment_whenDepartmentExists() {
        DepartmentResponse department = departmentService.createDepartment(departmentRequest);
        Long departmentId = department.getId();
        departmentService.deleteDepartmentById(departmentId);
        assertThat(departmentRepository.findById(departmentId)).isNotPresent();
    }



}
