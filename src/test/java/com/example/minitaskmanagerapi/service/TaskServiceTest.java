package com.example.minitaskmanagerapi.service;

import com.example.minitaskmanagerapi.dto.CreateTaskRequest;
import com.example.minitaskmanagerapi.dto.TaskResponse;
import com.example.minitaskmanagerapi.dto.UpdateTaskRequest;
import com.example.minitaskmanagerapi.exception.TaskNotFoundException;
import com.example.minitaskmanagerapi.model.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService();
    }

    @Test
    void create_shouldReturnTaskWithIdAndNewStatus() {
        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Buy milk");
        request.setDescription("2 liters");

        TaskResponse created = taskService.create(request);

        assertNotNull(created.getId());
        assertEquals("Buy milk", created.getTitle());
        assertEquals("2 liters", created.getDescription());
        assertEquals(TaskStatus.NEW, created.getStatus());
        assertNotNull(created.getCreatedAt());
    }

    @Test
    void getById_whenTaskExists_shouldReturnTask() {
        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Task 1");
        request.setDescription(null);

        TaskResponse created = taskService.create(request);

        TaskResponse found = taskService.getById(created.getId());

        assertEquals(created.getId(), found.getId());
        assertEquals("Task 1", found.getTitle());
    }

    @Test
    void getById_whenTaskDoesNotExist_shouldThrow() {
        assertThrows(TaskNotFoundException.class, () -> taskService.getById(999L));
    }

    @Test
    void update_whenTaskExists_shouldUpdateFields() {
        CreateTaskRequest create = new CreateTaskRequest();
        create.setTitle("Old");
        create.setDescription("Old desc");

        TaskResponse created = taskService.create(create);

        UpdateTaskRequest update = new UpdateTaskRequest();
        update.setTitle("New");
        update.setDescription("New desc");
        update.setStatus(TaskStatus.IN_PROGRESS);

        TaskResponse updated = taskService.update(created.getId(), update);

        assertEquals(created.getId(), updated.getId());
        assertEquals("New", updated.getTitle());
        assertEquals("New desc", updated.getDescription());
        assertEquals(TaskStatus.IN_PROGRESS, updated.getStatus());
    }

    @Test
    void delete_whenTaskExists_shouldRemoveTask() {
        CreateTaskRequest create = new CreateTaskRequest();
        create.setTitle("To delete");
        create.setDescription(null);

        TaskResponse created = taskService.create(create);

        taskService.delete(created.getId());

        assertThrows(TaskNotFoundException.class, () -> taskService.getById(created.getId()));
    }
}