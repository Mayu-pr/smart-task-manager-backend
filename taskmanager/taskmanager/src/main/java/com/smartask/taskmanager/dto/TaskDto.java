package com.smartask.taskmanager.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class TaskDto {
    
    private Long id;
    private String title;
    private String description;
    private boolean completed;
    private LocalDate dueDate;
}
