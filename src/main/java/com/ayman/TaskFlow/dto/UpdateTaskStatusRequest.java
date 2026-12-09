package com.ayman.TaskFlow.dto;

import com.ayman.TaskFlow.entity.TaskStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateTaskStatusRequest(
        @NotNull(message = "status is required")
        TaskStatus status
) {
}
