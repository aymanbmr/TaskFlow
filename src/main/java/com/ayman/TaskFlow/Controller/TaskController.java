package com.ayman.TaskFlow.Controller;

import com.ayman.TaskFlow.Entity.Task;
import com.ayman.TaskFlow.Service.TaskService;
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
    public ResponseEntity<List<Task>> getAllTasks(){
      return ResponseEntity.ok(taskService.getAllTasks());
  }
  @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable long id){
      return ResponseEntity.ok(taskService.getTaskById(id));
  }
  @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task){
      Task created = taskService.createTask(task);
      return ResponseEntity.status(HttpStatus.CREATED).body(created);
  }
  @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task task){
      return ResponseEntity.ok(taskService.updateTask(id,task));
  }
  @DeleteMapping("/{id}")
    public ResponseEntity<Task> deleteTask(@PathVariable Long id){
      taskService.deleteTask(id);
      return ResponseEntity.noContent().build();
  }

}
