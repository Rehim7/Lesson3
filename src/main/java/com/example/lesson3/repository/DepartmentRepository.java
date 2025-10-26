package com.example.lesson3.repository;

import com.example.lesson3.dto.DepartmentResponse;
import com.example.lesson3.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
    DepartmentResponse getDepartmentById(Long id);
}
