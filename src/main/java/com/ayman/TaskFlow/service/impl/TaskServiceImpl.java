package com.ayman.TaskFlow.service.impl;

import com.ayman.TaskFlow.dto.CreateTaskRequest;
import com.ayman.TaskFlow.dto.TaskResponse;
import com.ayman.TaskFlow.dto.UpdateTaskRequest;
import com.ayman.TaskFlow.dto.UpdateTaskStatusRequest;
import com.ayman.TaskFlow.entity.Task;
import com.ayman.TaskFlow.entity.TaskStatus;
import com.ayman.TaskFlow.mapper.TaskMapper;
import com.ayman.TaskFlow.repository.TaskRepository;
import com.ayman.TaskFlow.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    @Override
    public List<TaskResponse> getAllTasks(){

        return taskRepository.findAll().stream().map(taskMapper :: toResponse).toList();
    }
    public TaskResponse getTaskById(Long id){
        Task task = findTaskOrThrow(id);
        return taskMapper.toResponse(task);
    }
    @Override
    public TaskResponse createTask(CreateTaskRequest request){
        Task task = taskMapper.toEntity(request);
        Task saved = taskRepository.save(task);
        return taskMapper.toResponse(saved);
    }
    @Override
    public TaskResponse updateTask(Long id, UpdateTaskRequest request){
        Task task = findTaskOrThrow(id);
        taskMapper.updateEntity(task,request);
        Task saved =taskRepository.save(task);
        return taskMapper.toResponse(saved);
    }
    @Override
    public TaskResponse updateTaskStatus(Long id, TaskStatus status){
        Task task= findTaskOrThrow(id);
        task.setStatus(status);
        Task saved = taskRepository.save(task);
        return taskMapper.toResponse(saved);
    }
    @Override
    public void deleteTask(Long id){
        Task task = findTaskOrThrow(id);
        taskRepository.delete(task);
    }
    private Task findTaskOrThrow(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }
}
