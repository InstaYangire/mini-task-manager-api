package com.example.minitaskmanagerapi.dto;

import com.example.minitaskmanagerapi.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateTaskRequest {

    @NotBlank(message = "Title must not be blank")
    @Size(max = 255, message = "Title must be shorter than 255 characters")
    private String title;

    @Size(max = 1000, message = "Description must be shorter than 1000 characters")
    private String description;

    @NotNull(message = "Status must not be null")
    private TaskStatus status;
}