package com.nandha.EmployeeTaskManagementSystem.controller;

import com.nandha.EmployeeTaskManagementSystem.dto.EmployeeDTO;
import com.nandha.EmployeeTaskManagementSystem.dto.TaskDTO;
import com.nandha.EmployeeTaskManagementSystem.model.Employee;
import com.nandha.EmployeeTaskManagementSystem.model.Task;
import com.nandha.EmployeeTaskManagementSystem.service.EmployeeService;
import com.nandha.EmployeeTaskManagementSystem.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private TaskService taskService;

    @PostMapping("/addEmp")
    public ResponseEntity<EmployeeDTO> addEmployee(@Valid @RequestBody EmployeeDTO employeeDTO) {

        EmployeeDTO savedEmployee = employeeService.addEmployee(employeeDTO);

        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees() {

        return ResponseEntity.ok(employeeService.getAllEmployees());
    }


    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long id) {

        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {

        return ResponseEntity.ok(employeeService.deleteEmployee(id));
    }


    @GetMapping("/{id}/tasks")
    public ResponseEntity<List<TaskDTO>> getTasksByEmployee(@PathVariable Long id) {

        return ResponseEntity.ok(taskService.getTasksByEmployee(id));
    }
    @GetMapping("/sort/salary")
    public ResponseEntity<List<Employee>> sortEmployeeSalary() {

        return ResponseEntity.ok(employeeService.sortEmployeeBySalary());

    }
    @GetMapping("/highest-salary")
    public ResponseEntity<Employee> highestSalary() {

        return ResponseEntity.ok(employeeService.highestPaidEmployee());

    }
    @GetMapping("/reports/task-count")
    public ResponseEntity<Map<String, Integer>> taskCountReport() {

        return ResponseEntity.ok(employeeService.taskCountPerEmployee());

    }


}