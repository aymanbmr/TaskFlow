package com.ayman.TaskFlow.dto;

import com.ayman.TaskFlow.entity.TaskPriority;
import com.ayman.TaskFlow.entity.TaskStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateTaskRequest(
        @NotBlank(message="title is required")
        @Size(max=100, message ="title must be at 100 charachters")
        String title,
        @Size(max = 1000, message="description must be at 1000 characters")
        String description,
        TaskPriority priority,
        @FutureOrPresent(message = "due date can't be ")
        LocalDate dueDate
) {

}
