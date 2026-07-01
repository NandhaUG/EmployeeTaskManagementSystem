package com.nandha.EmployeeTaskManagementSystem.controller;

import com.nandha.EmployeeTaskManagementSystem.dto.TaskDTO;
import com.nandha.EmployeeTaskManagementSystem.model.Task;
import com.nandha.EmployeeTaskManagementSystem.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskDTO> createTask(@Valid @RequestBody TaskDTO taskDTO) {

        TaskDTO savedTask = taskService.createTask(taskDTO);

        return new ResponseEntity<>(savedTask, HttpStatus.CREATED);
    }

    @PutMapping("/{taskId}/assign/{employeeId}")
    public ResponseEntity<TaskDTO> assignTask(@PathVariable Long taskId,
                                           @PathVariable Long employeeId) {

        return ResponseEntity.ok(taskService.assignTask(taskId, employeeId));
    }

    // Update Status
    @PutMapping("/{taskId}/status")
    public ResponseEntity<TaskDTO> updateStatus(@PathVariable Long taskId,
                                             @RequestParam String status) {

        return ResponseEntity.ok(taskService.updateTaskStatus(taskId, status));
    }


    @GetMapping("/sort/priority")
    public ResponseEntity<List<Task>> sortTasksByPriority() {

        return ResponseEntity.ok(taskService.sortTasksByPriority());
    }


    @GetMapping("/completed")
    public ResponseEntity<List<Task>> completedTasks() {

        return ResponseEntity.ok(taskService.getCompletedTasks());
    }

}