package com.ayman.TaskFlow.Service;

import com.ayman.TaskFlow.Entity.Task;

import java.util.List;

public interface TaskService {
    List<Task> getAllTasks();
    Task getTaskById(Long id);
    Task createTask(Task task);
    Task updateTask(Long id, Task task);
    void deleteTask(Long task);

}
