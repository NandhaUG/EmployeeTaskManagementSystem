package com.nandha.EmployeeTaskManagementSystem.service;

import com.nandha.EmployeeTaskManagementSystem.dto.TaskDTO;
import com.nandha.EmployeeTaskManagementSystem.model.Employee;
import com.nandha.EmployeeTaskManagementSystem.model.Task;
import com.nandha.EmployeeTaskManagementSystem.repository.EmployeeRepository;
import com.nandha.EmployeeTaskManagementSystem.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private EmployeeRepository employeeRepository;


    public TaskDTO createTask(TaskDTO dto) {

        Task task = convertToEntity(dto);

        Task savedTask = taskRepository.save(task);

        return convertToDTO(savedTask);
    }


    public TaskDTO assignTask(Long taskId, Long employeeId) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new RuntimeException("Task Not Found"));

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee Not Found"));

        task.setEmployee(employee);

        Task savedTask = taskRepository.save(task);

        return convertToDTO(savedTask);
    }
    public TaskDTO updateTaskStatus(Long taskId, String status) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new RuntimeException("Task Not Found"));

        task.setStatus(status);

        Task updatedTask = taskRepository.save(task);

        return convertToDTO(updatedTask);
    }
    public List<TaskDTO> getTasksByEmployee(Long employeeId) {

        return taskRepository.findByEmployeeId(employeeId)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<Task> sortTasksByPriority() {

        List<Task> tasks = taskRepository.findAll();

        tasks.sort((t1, t2) -> {

            List<String> order = List.of("HIGH", "MEDIUM", "LOW");

            return Integer.compare(
                    order.indexOf(t1.getPriority()),
                    order.indexOf(t2.getPriority())
            );
        });

        return tasks;
    }


    public List<Task> getCompletedTasks() {

        return taskRepository.findAll()
                .stream()
                .filter(task -> task.getStatus().equalsIgnoreCase("completed"))
                .collect(Collectors.toList());
    }
    public TaskDTO convertToDTO(Task task) {

        TaskDTO dto = new TaskDTO();

        dto.setTaskId(task.getTaskId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());
        dto.setPriority(task.getPriority());

        if (task.getEmployee() != null) {
            dto.setEmployeeId(task.getEmployee().getId());
        }

        return dto;
    }
    public Task convertToEntity(TaskDTO dto) {

        Task task = new Task();

        task.setTaskId(dto.getTaskId());
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());
        task.setPriority(dto.getPriority());

        return task;
    }

}