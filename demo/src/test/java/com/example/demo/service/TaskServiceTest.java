package com.example.demo.service;

import com.example.demo.entity.Task;
import com.example.demo.entity.Status;
import com.example.demo.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskServiceTest {

    private final TaskRepository taskRepository = mock(TaskRepository.class);
    private final ExternalSyncService externalSyncService = mock(ExternalSyncService.class);

    private final TaskServiceImpl taskService =
            new TaskServiceImpl(taskRepository, externalSyncService);

    @Test
    void testGetTaskById() {

        UUID id = UUID.randomUUID();

        Task task = new Task();
        task.setId(id);
        task.setTitle("Test Task");

        when(taskRepository.findById(id)).thenReturn(Optional.of(task));

        Optional<Task> result = taskService.getById(id);

        assertEquals("Test Task", result.get().getTitle());
    }

    @Test
    void testDeleteTask() {

        UUID id = UUID.randomUUID();

        doNothing().when(taskRepository).deleteById(id);

        taskService.delete(id);

        verify(taskRepository, times(1)).deleteById(id);
    }

    // ✅ ADD THIS TEST HERE
    @Test
    void testSyncTriggeredWhenTaskCompleted() {

        UUID id = UUID.randomUUID();

        Task task = new Task();
        task.setId(id);
        task.setStatus(Status.COMPLETED);

        when(taskRepository.findById(id)).thenReturn(Optional.of(task));
        when(taskRepository.save(Mockito.any(Task.class))).thenReturn(task);

        taskService.update(id, task);

        verify(externalSyncService, times(1)).syncTask(task);
    }

}