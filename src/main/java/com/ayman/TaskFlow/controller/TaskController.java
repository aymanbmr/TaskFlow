package com.ayman.TaskFlow.controller;

import com.ayman.TaskFlow.dto.CreateTaskRequest;
import com.ayman.TaskFlow.dto.TaskResponse;
import com.ayman.TaskFlow.dto.UpdateTaskRequest;
import com.ayman.TaskFlow.dto.UpdateTaskStatusRequest;
import com.ayman.TaskFlow.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
  private final TaskService taskService;
  @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks(){
      return ResponseEntity.ok(taskService.getAllTasks());
  }
  @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable long id){
      return ResponseEntity.ok(taskService.getTaskById(id));
  }
  @PostMapping
    public ResponseEntity<TaskResponse> createTask(@RequestBody CreateTaskRequest task){
      TaskResponse created = taskService.createTask(task);
      return ResponseEntity.status(HttpStatus.CREATED).body(created);
  }
  @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id, @Valid @RequestBody UpdateTaskRequest task){
      return ResponseEntity.ok(taskService.updateTask(id,task));
  }
  @PatchMapping("/{id}/status")
  public ResponseEntity<TaskResponse> updateTaskStatus(@PathVariable Long id, @Valid @RequestBody UpdateTaskStatusRequest request){
    return ResponseEntity.ok(taskService.updateTaskStatus(id,request.status()));
  }
  @DeleteMapping("/{id}")
    public ResponseEntity<TaskResponse> deleteTask(@PathVariable Long id){
      taskService.deleteTask(id);
      return ResponseEntity.noContent().build();
  }

}
