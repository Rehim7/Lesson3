package com.example.lesson3.repository;

import com.example.lesson3.dto.DepartmentResponse;
import com.example.lesson3.dto.EmployeeResponse;
import com.example.lesson3.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {


    EmployeeResponse getEmployeeById(Long id);

    List<Employee> findAllByPosition(String position);

    List<Employee> findEmployeeByEmail(String email);

    List<Employee> getEmployeeByEmail(String email);

    List<Employee> findByFullName(String fullName);

    Employee findByEmail(String email);
}
