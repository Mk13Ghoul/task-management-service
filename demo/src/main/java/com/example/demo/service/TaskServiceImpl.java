package com.example.demo.service;

import com.example.demo.entity.Status;
import com.example.demo.entity.Task;
import com.example.demo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final ExternalSyncService externalSyncService;

    public TaskServiceImpl(TaskRepository taskRepository,
                           ExternalSyncService externalSyncService) {
        this.taskRepository = taskRepository;
        this.externalSyncService = externalSyncService;
    }

    @Override
    public Task create(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAll() {
        return taskRepository.findAll();
    }

    @Override
    public Optional<Task> getById(UUID id) {
        return taskRepository.findById(id);
    }

    @Override
    public Task update(UUID id, Task task) {

        Task existing = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        existing.setTitle(task.getTitle());
        existing.setDescription(task.getDescription());
        existing.setPriority(task.getPriority());
        existing.setStatus(task.getStatus());

        Task saved = taskRepository.save(existing);

        if (saved.getStatus() == Status.COMPLETED) {
            externalSyncService.syncTask(saved);
        }

        return saved;
    }

    @Override
    public void delete(UUID id) {
        taskRepository.deleteById(id);
    }
}