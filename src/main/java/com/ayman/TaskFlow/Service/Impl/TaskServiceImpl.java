package com.ayman.TaskFlow.Service.Impl;

import com.ayman.TaskFlow.Entity.Task;
import com.ayman.TaskFlow.Repository.TaskRepository;
import com.ayman.TaskFlow.Service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;

    @Override
    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }
    public Task getTaskById(Long id){
        return taskRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("task not found with this id: "+id));
    }
    @Override
    public Task createTask(Task task){
        return taskRepository.save(task);
    }
    @Override
    public Task updateTask(Long id, Task task){
        Task existing = getTaskById(id);
        existing.setTitle(task.getTitle());
        existing.setDescription(task.getDescription());
        existing.setStatus(task.getStatus());
        existing.setPriority(task.getPriority());
        existing.setDueDate(task.getDueDate());
        return taskRepository.save(existing);
    }
    @Override
    public void deleteTask(Long id){
        Task existing = getTaskById(id);
        taskRepository.delete(existing);
    }
}
