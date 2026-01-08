package com.example.lesson3.repository;

import com.example.lesson3.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    Optional<Object> findByName(String name);


    Department findDepartmentById(Long id);

}
