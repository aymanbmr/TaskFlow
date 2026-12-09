package com.ayman.TaskFlow.service;

import com.ayman.TaskFlow.dto.CreateTaskRequest;
import com.ayman.TaskFlow.dto.TaskResponse;
import com.ayman.TaskFlow.dto.UpdateTaskRequest;
import com.ayman.TaskFlow.dto.UpdateTaskStatusRequest;
import com.ayman.TaskFlow.entity.Task;
import com.ayman.TaskFlow.entity.TaskStatus;

import java.util.List;

public interface TaskService {
    List<TaskResponse> getAllTasks();
    TaskResponse getTaskById(Long id);
    TaskResponse createTask(CreateTaskRequest task);
    TaskResponse updateTask(Long id, UpdateTaskRequest task);
    TaskResponse updateTaskStatus(Long id, TaskStatus status);
    void deleteTask(Long task);

}
