package com.example.lesson3.service;

import com.example.lesson3.dto.DepartmentRequest;
import com.example.lesson3.dto.DepartmentResponse;
import com.example.lesson3.exceptions.DepartmentNameAlreadyExist;
import com.example.lesson3.exceptions.DepartmentNotFound;
import com.example.lesson3.model.Department;
import com.example.lesson3.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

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
        Department departmentNotFound = departmentRepository.findById(id).orElseThrow(() -> new DepartmentNotFound("Department not found"));
        DepartmentResponse departmentResponse = new DepartmentResponse();
        departmentResponse.setId(departmentNotFound.getId());
        departmentResponse.setName(departmentNotFound.getName());
        departmentResponse.setLocation(departmentNotFound.getLocation());
        departmentResponse.setPhoneNumber(departmentNotFound.getPhoneNumber());
        return departmentResponse;
    }



    public DepartmentResponse createDepartment(DepartmentRequest departmentRequest) {
        departmentRepository.findByName((departmentRequest.getName())).ifPresent(d -> {
            throw new DepartmentNameAlreadyExist("Department with name " + departmentRequest.getName() + " already exists");
        });
        departmentRepository.findByName(departmentRequest.getName()).ifPresent(newDepartment -> { throw new  DepartmentNameAlreadyExist("Department with name " + departmentRequest.getName() + " already exists");});
        Department department = new Department();
        department.setName(departmentRequest.getName());
        department.setLocation(departmentRequest.getLocation());
        department.setPhoneNumber(departmentRequest.getPhoneNumber());
        departmentRepository.save(department);

        DepartmentResponse departmentResponse = new DepartmentResponse();
        departmentResponse.setId(department.getId());
        departmentResponse.setName(department.getName());
        departmentResponse.setLocation(department.getLocation());
        departmentResponse.setPhoneNumber(department.getPhoneNumber());
        return departmentResponse;
    }

    public void deleteDepartmentById(Long id) {
        departmentRepository.findById(id).orElseThrow(() -> new DepartmentNotFound("Department with id " + id + " not found"));
        departmentRepository.delete(departmentRepository.findDepartmentById((id)));
    }

public DepartmentResponse updateDepartment(Long id, DepartmentRequest departmentRequest) {
    departmentRepository.findById(id).orElseThrow(() -> new DepartmentNotFound("Department with id " + id + " not found"));

    Department departmentByIdd = departmentRepository.findDepartmentById((id));
    departmentByIdd.setName(departmentRequest.getName());
    departmentByIdd.setLocation(departmentRequest.getLocation());
    departmentByIdd.setPhoneNumber(departmentRequest.getPhoneNumber());

    departmentRepository.save(departmentByIdd);

    DepartmentResponse departmentResponse = new DepartmentResponse();
    departmentResponse.setId(departmentByIdd.getId());
    departmentResponse.setName(departmentRequest.getName());
    departmentResponse.setLocation(departmentRequest.getLocation());
    departmentResponse.setPhoneNumber(departmentRequest.getPhoneNumber());
    return departmentResponse;
}


}
