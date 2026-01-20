package com.example.minitaskmanagerapi.controller;

import com.example.minitaskmanagerapi.dto.TaskResponse;
import com.example.minitaskmanagerapi.exception.GlobalExceptionHandler;
import com.example.minitaskmanagerapi.exception.TaskNotFoundException;
import com.example.minitaskmanagerapi.model.TaskStatus;
import com.example.minitaskmanagerapi.service.TaskService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = TaskController.class)
@Import(GlobalExceptionHandler.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    @Test
    void create_whenValid_shouldReturn200AndBody() throws Exception {
        TaskResponse response = new TaskResponse(1L, "Buy milk", "2 liters", TaskStatus.NEW, LocalDateTime.now());
        Mockito.when(taskService.create(any())).thenReturn(response);

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Buy milk\",\"description\":\"2 liters\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("NEW"));
    }

    @Test
    void create_whenInvalid_shouldReturn400WithErrorResponse() throws Exception {
        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"\",\"description\":\"x\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation failed"))
                .andExpect(jsonPath("$.details").isArray());
    }

    @Test
    void getById_whenNotFound_shouldReturn404() throws Exception {
        Mockito.when(taskService.getById(999L)).thenThrow(new TaskNotFoundException(999L));

        mockMvc.perform(get("/tasks/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Not found"))
                .andExpect(jsonPath("$.details").isArray());
    }

    @Test
    void getAll_shouldReturnList() throws Exception {
        TaskResponse response = new TaskResponse(1L, "T1", null, TaskStatus.NEW, LocalDateTime.now());
        Mockito.when(taskService.getAll(null)).thenReturn(List.of(response));

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));
    }

    @Test
    void delete_shouldReturn204() throws Exception {
        mockMvc.perform(delete("/tasks/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void filterByStatus_invalidEnum_shouldReturn400() throws Exception {
        mockMvc.perform(get("/tasks").param("status", "FINISHED"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Bad request"))
                .andExpect(jsonPath("$.details").isArray());
    }

    @Test
    void update_whenValid_shouldReturn200() throws Exception {
        TaskResponse response = new TaskResponse(1L, "New", "d", TaskStatus.DONE, LocalDateTime.now());
        Mockito.when(taskService.update(eq(1L), any())).thenReturn(response);

        mockMvc.perform(put("/tasks/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"New\",\"description\":\"d\",\"status\":\"DONE\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("DONE"))
                .andExpect(jsonPath("$.title").value("New"));
    }
}