package com.example.demo.service;

import com.example.demo.entity.Task;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskService {

    Task create(Task task);

    List<Task> getAll();

    Optional<Task> getById(UUID id);

    Task update(UUID id, Task task);

    void delete(UUID id);
}