package com.nandha.EmployeeTaskManagementSystem.service;

import com.nandha.EmployeeTaskManagementSystem.dto.EmployeeDTO;
import com.nandha.EmployeeTaskManagementSystem.model.Employee;
import com.nandha.EmployeeTaskManagementSystem.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public EmployeeDTO addEmployee(EmployeeDTO dto) {

        Employee employee = convertToEntity(dto);

        if (employeeRepository.findByEmail(employee.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        Employee savedEmployee = employeeRepository.save(employee);

        return convertToDTO(savedEmployee);
    }
    public List<EmployeeDTO> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }
    public EmployeeDTO getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee Not Found"));

        return convertToDTO(employee);
    }

    public String deleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("employee not found"));

        employeeRepository.delete(employee);

        return "employee deleted successfully";
    }

    public List<Employee> sortEmployeeBySalary() {

        List<Employee> employees = employeeRepository.findAll();

        employees.sort(Comparator.comparing(Employee::getSalary));

        return employees;
    }

    public Employee highestPaidEmployee() {

        return employeeRepository.findAll()
                .stream()
                .max(Comparator.comparing(Employee::getSalary))
                .orElseThrow(() ->
                        new RuntimeException("No Employee Found"));
    }
    public Map<String, Integer> taskCountPerEmployee() {

        List<Employee> employees = employeeRepository.findAll();

        Map<String, Integer> report = new HashMap<>();

        for (Employee employee : employees) {

            report.put(employee.getName(), employee.getTasks().size());

        }

        return report;
    }
    public EmployeeDTO convertToDTO(Employee employee) {

        EmployeeDTO dto = new EmployeeDTO();

        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setDepartment(employee.getDepartment());
        dto.setSalary(employee.getSalary());

        return dto;
    }


    public Employee convertToEntity(EmployeeDTO dto) {

        Employee employee = new Employee();

        employee.setId(dto.getId());
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());

        return employee;
    }

}
