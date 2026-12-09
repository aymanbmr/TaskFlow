package com.ayman.TaskFlow.mapper;

import com.ayman.TaskFlow.dto.CreateTaskRequest;
import com.ayman.TaskFlow.dto.TaskResponse;
import com.ayman.TaskFlow.dto.UpdateTaskRequest;
import com.ayman.TaskFlow.entity.Task;
import com.ayman.TaskFlow.entity.TaskPriority;
import com.ayman.TaskFlow.entity.TaskStatus;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    public Task toEntity(CreateTaskRequest request){
        Task task = new Task();
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setStatus(TaskStatus.TODO);
        task.setPriority(request.priority() !=null ?  request.priority(): TaskPriority.MEDIUM);
        task.setDueDate(request.dueDate());
        return task;
    }
    public void updateEntity(Task task, UpdateTaskRequest request){
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setStatus(request.status());
        task.setPriority(request.priority());
        task.setDueDate(request.dueDate());
    }
    public TaskResponse toResponse(Task task){

    return new TaskResponse(
            task.getId(),
            task.getDescription(),
            task.getDescription(),
            task.getStatus(),
            task.getPriority(),
            task.getDueDate(),
            task.getCreatedAt(),
            task.getUpdatedAt()

    );
    }
}
