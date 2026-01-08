package com.example.lesson3.service;

import com.example.lesson3.dto.DepartmentRequest;
import com.example.lesson3.dto.DepartmentResponse;
import com.example.lesson3.exceptions.DepartmentNotFound;
import com.example.lesson3.model.Department;
import com.example.lesson3.repository.DepartmentRepository;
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

@ExtendWith(MockitoExtension.class)
public class DepartmentServiceTest {
   @Mock
    private DepartmentRepository departmentRepository;
   @InjectMocks
    private DepartmentService departmentService;

    private DepartmentRequest dr;
    private Department department;
    private DepartmentResponse departmentResponse;
   @BeforeEach
     void setUp() {
       department = new Department();
       department.setId(1L);
       department.setName("HR");
       department.setLocation("Baku");
       department.setPhoneNumber("123456789");

       dr = new DepartmentRequest();
       dr.setLocation("Baku");
       dr.setPhoneNumber("123456789");
       dr.setName("HR");

       departmentResponse = new DepartmentResponse();
       departmentResponse.setName("HR");
       departmentResponse.setPhoneNumber("123456789");
       departmentResponse.setLocation("Baku");
       departmentResponse.setId(1L);
   }

   //Create metodlari

   @Test
    void createDepartment_shouldCreateDepartment_whenDepartmentDoesntExist() {
       Mockito.when(departmentRepository.findByName(dr.getName())).thenReturn(Optional.empty());
       Mockito.when(departmentRepository.save(any(Department.class))).thenReturn(department);

       DepartmentResponse departmentResponse1 = departmentService.createDepartment(dr);

       assertNotNull(departmentResponse1);
       assertEquals(departmentResponse, departmentResponse1);
       Mockito.verify(departmentRepository, Mockito.times(1)).findByName(dr.getName());
       Mockito.verify(departmentRepository, Mockito.times(1)).save(department);
   }

   @Test void createDepartment_shouldCreateDepartment_whenDepartmentExist() {
       Mockito.when(departmentRepository.findByName(dr.getName())).thenReturn(Optional.of(department));
       assertThrows(RuntimeException.class,() -> departmentService.createDepartment(dr));

       Mockito.verify(departmentRepository, Mockito.times(1)).findByName(dr.getName());
       Mockito.verify(departmentRepository, Mockito.never()).save(any(Department.class));
   }

   // ----------------------------------------------------

    // GetAll metodu
   @Test
    void getAllDepartments_shouldReturnAllDepartments() {
       Mockito.when(departmentRepository.findAll()).thenReturn(Arrays.asList(department));

       List<DepartmentResponse> departmentResponseList = departmentService.getAllDepartments();

       assertNotNull(departmentResponseList);
       assertEquals(1, departmentService.getAllDepartments().size());
       assertEquals(departmentResponse,departmentResponseList.get(0));
       Mockito.verify(departmentRepository, Mockito.times(2)).findAll();
   }

   // ----------------------------------------------------

    //GetDepartmentById metodu

   @Test
    void getDepartmentById_shouldReturnDepartment_whenDepartmentExist() {
       Mockito.when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));

       DepartmentResponse departmentResponse1 = departmentService.getDepartmentById(1L);

//       assertNotNull(departmentResponse1);
       assertEquals(departmentResponse, departmentResponse1);
       Mockito.verify(departmentRepository, Mockito.times(1)).findById(1L);
   }

   @Test
   void getDepartmentById_shouldThrowException_whenDepartmentDoesntExist() {
       Mockito.when(departmentRepository.findById(1L)).thenReturn(Optional.empty());
       assertThrows(DepartmentNotFound.class, () -> departmentService.getDepartmentById(1L));
       Mockito.verify(departmentRepository, Mockito.times(1)).findById(1L);

   }

   // -------------------------------------------------------

    // Delete metodlari

   @Test
    void deleteDepartmentById_shouldDeleteDepartment_whenDepartmentExist() {
       Mockito.when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));

       doNothing().when(departmentRepository).delete(department);

       departmentService.deleteDepartmentById(1L);

       Mockito.verify(departmentRepository, Mockito.times(1)).findById(1L);
       Mockito.verify(departmentRepository, Mockito.times(1)).delete(department);
   }

   @Test
   void deleteDepartmentById_shouldThrowException_whenDepartmentDoesntExist() {
       Mockito.when(departmentRepository.findById(1L)).thenReturn(Optional.empty());
       assertThrows(DepartmentNotFound.class, () -> departmentService.deleteDepartmentById(1L));
       Mockito.verify(departmentRepository, Mockito.times(1)).findById(1L);
   }

   // -------------------------------------------------------

    // Update metodlari

   @Test
    void updateDepartmentById_shouldUpdateDepartment_whenDepartmentExist() {
       Mockito.when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));
       Mockito.when(departmentRepository.save(any(Department.class))).thenReturn(department);

       DepartmentResponse departmentResponse1 = departmentService.updateDepartment(1L,dr);

       assertNotNull(departmentResponse1);
       assertEquals(departmentResponse, departmentResponse1);
       Mockito.verify(departmentRepository, Mockito.times(1)).findById(1L);
       Mockito.verify(departmentRepository, Mockito.times(1)).save(department);
   }

   @Test
    void updateDepartmentById_shouldThrowException_whenDepartmentDoesntExist() {
       Mockito.when(departmentRepository.findById(1L)).thenReturn(Optional.empty());
       assertThrows(DepartmentNotFound.class,() -> departmentService.updateDepartment(1L,dr));
       Mockito.verify(departmentRepository, Mockito.times(1)).findById(1L);
   }

   // ------------------------------------------------------




}
