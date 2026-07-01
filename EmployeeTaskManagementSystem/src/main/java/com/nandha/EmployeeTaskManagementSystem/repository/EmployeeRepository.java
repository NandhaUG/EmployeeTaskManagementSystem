package com.nandha.EmployeeTaskManagementSystem.repository;

import com.nandha.EmployeeTaskManagementSystem.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);

}