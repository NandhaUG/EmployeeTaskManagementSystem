package com.nandha.EmployeeTaskManagementSystem.repository;

import com.nandha.EmployeeTaskManagementSystem.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByEmployeeId(Long employeeId);

    List<Task> findByStatus(String status);

}