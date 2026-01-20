package com.example.minitaskmanagerapi.service;

import com.example.minitaskmanagerapi.dto.CreateTaskRequest;
import com.example.minitaskmanagerapi.dto.TaskResponse;
import com.example.minitaskmanagerapi.exception.TaskNotFoundException;
import com.example.minitaskmanagerapi.mapper.TaskMapper;
import com.example.minitaskmanagerapi.model.Task;
import com.example.minitaskmanagerapi.model.TaskStatus;
import org.springframework.stereotype.Service;
import com.example.minitaskmanagerapi.dto.UpdateTaskRequest;

import java.util.*;

@Service
public class TaskService {

    private final Map<Long, Task> tasks = new TreeMap<>();
    private long nextId = 1;

    public TaskResponse create(CreateTaskRequest request) {
        long id = nextId++;
        Task task = TaskMapper.toTask(request, id);
        tasks.put(id, task);
        return TaskMapper.toResponse(task);
    }

    public TaskResponse getById(Long id) {
        Task task = tasks.get(id);
        if (task == null) {
            throw new TaskNotFoundException(id);
        }
        return TaskMapper.toResponse(task);
    }

    public List<TaskResponse> getAll() {
        return getAll(null);
    }

    public List<TaskResponse> getAll(TaskStatus status) {
        List<TaskResponse> result = new ArrayList<>();

        for (Task task : tasks.values()) {
            if (status == null || task.getStatus() == status) {
                result.add(TaskMapper.toResponse(task));
            }
        }

        return result;
    }

    public TaskResponse update(Long id, UpdateTaskRequest request) {
        Task task = tasks.get(id);
        if (task == null) {
            throw new TaskNotFoundException(id);
        }

        TaskMapper.applyUpdate(task, request);
        return TaskMapper.toResponse(task);
    }

    public void delete(Long id) {
        Task removed = tasks.remove(id);
        if (removed == null) {
            throw new TaskNotFoundException(id);
        }
    }

    public void deleteAll() {
        tasks.clear();
        nextId = 1;
    }
}