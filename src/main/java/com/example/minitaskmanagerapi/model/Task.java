package com.example.minitaskmanagerapi.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class Task {

    private final Long id;

    @Setter
    private String title;

    @Setter
    private String description;

    @Setter
    private TaskStatus status;

    private final LocalDateTime createdAt;
}