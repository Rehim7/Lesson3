package com.example.lesson3.service;

import com.example.lesson3.dto.DepartmentRequest;
import com.example.lesson3.dto.DepartmentResponse;
import com.example.lesson3.model.Department;
import com.example.lesson3.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class DepartmentService {
    private DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<DepartmentResponse> getAllDepartments() {
        return departmentRepository.findAll().stream().map(departmet -> new DepartmentResponse(
                departmet.getId(),
                departmet.getName(),
                departmet.getLocation(),
                departmet.getPhoneNumber()
        )).toList();
    }

    public DepartmentResponse getDepartmentById(Long id) {
        return departmentRepository.getDepartmentById(id);
    }

    public DepartmentResponse createDepartment(DepartmentRequest departmentRequest) {

        Department department = new Department();
        department.setName(departmentRequest.getDepartmentName());
        department.setLocation(departmentRequest.getLocation());
        department.setPhoneNumber(departmentRequest.getPhoneNumber());
        departmentRepository.save(department);

        DepartmentResponse departmentResponse = new DepartmentResponse();
        departmentResponse.setId(department.getId());
        departmentResponse.setDepartmentName(department.getName());
        departmentResponse.setLocation(department.getLocation());
        departmentResponse.setPhoneNumber(department.getPhoneNumber());
        return departmentResponse;
    }

    public void deleteDepartmentById(Long id) {
        departmentRepository.deleteById(id);
    }

public DepartmentResponse updateEmployee(Long id, DepartmentRequest departmentRequest) {
    return null;
}


}
