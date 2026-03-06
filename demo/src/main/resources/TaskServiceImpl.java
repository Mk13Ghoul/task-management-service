package com.example.demo.service;

import com.example.demo.entity.Task;
import com.example.demo.exception.TaskNotFoundException;
import com.example.demo.repository.TaskRepository;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Status;

import java.util.List;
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
    public Task getById(UUID id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));
    }

    @Override
    public List<Task> getAll() {
        return taskRepository.findAll();
    }

    @Override
    public Task update(UUID id, Task updatedTask) {
        @Override
        public Task update(UUID id, Task task) {

            Task existing = getById(id);

            existing.setTitle(task.getTitle());
            existing.setDescription(task.getDescription());
            existing.setPriority(task.getPriority());
            existing.setStatus(task.getStatus());

            Task saved = taskRepository.save(existing);

            // ✅ STEP 5 — Trigger external API when completed
            if (saved.getStatus() == Status.COMPLETED) {
                externalSyncService.syncTask(saved);
            }

            return saved;
        }
    }

    @Override
    public void delete(UUID id) {
        Task existing = getById(id);
        taskRepository.delete(existing);
    }
}