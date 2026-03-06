package com.example.demo.controller;

import jakarta.validation.Valid;
import com.example.demo.dto.TaskRequest;
import com.example.demo.entity.Task;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Task;
import com.example.demo.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // CREATE
    @PostMapping
    public Task create(@Valid @RequestBody TaskRequest request) {

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setStatus(request.getStatus());

        return taskService.create(task);
    }

    // GET ALL
    @GetMapping
    public List<Task> getAll() {
        return taskService.getAll();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(@PathVariable UUID id) {

        Task task = taskService.getById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        return ResponseEntity.ok(task);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Task update(@PathVariable UUID id,
                       @RequestBody Task task) {
        return taskService.update(id, task);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        taskService.delete(id);
    }
}