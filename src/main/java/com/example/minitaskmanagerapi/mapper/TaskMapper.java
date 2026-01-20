package com.example.minitaskmanagerapi.mapper;

import com.example.minitaskmanagerapi.dto.CreateTaskRequest;
import com.example.minitaskmanagerapi.dto.TaskResponse;
import com.example.minitaskmanagerapi.dto.UpdateTaskRequest;
import com.example.minitaskmanagerapi.model.Task;
import com.example.minitaskmanagerapi.model.TaskStatus;

import java.time.LocalDateTime;

public class TaskMapper {

    public static Task toTask(CreateTaskRequest request, Long id) {
        return new Task(
                id,
                request.getTitle(),
                request.getDescription(),
                TaskStatus.NEW,
                LocalDateTime.now()
        );
    }

    public static TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt()
        );
    }

    public static void applyUpdate(Task task, UpdateTaskRequest request) {
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
    }
}