/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kieran.taskmanager.controller;
import com.kieran.taskmanager.model.Task;
import com.kieran.taskmanager.service.TaskService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



/**
 *
 * @author kieran.gordon
 */

@RestController
@RequestMapping("/api/tasks")
public class TaskController 
{
    private final TaskService taskService;
    
    public TaskController(TaskService taskService)
    {
        this.taskService = taskService;
    }
    
    @GetMapping
    public List<Task> getAllTasks()
    {
        return taskService.getAllTasks();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id)
    {
        return taskService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task)
    {
        Task newTask = taskService.createTask(task);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(newTask);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task updatedTask)
    {
        return taskService.updateTask(id, updatedTask)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id)
    {
        boolean deleted = taskService.deleteTask(id);
        
        if(deleted)
        {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.notFound().build();
    }
}
