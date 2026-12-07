/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kieran.taskmanager.service;
import com.kieran.taskmanager.model.Task;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;



/**
 *
 * @author kieran.gordon
 */
@Service
public class TaskService 
{
    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);
    
    public List<Task> getAllTasks()
    {
        return tasks;
    }
    
    public Optional<Task> getTaskById(Long id)
    {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }
    
    public Task createTask(Task task)
    {
        task.setId(counter.getAndIncrement());
        tasks.add(task);
        return task;
    }
    
    public Optional<Task> updateTask(Long id, Task updatedTask)
    {
        Optional<Task> existingTask = getTaskById(id);
        
        if(existingTask.isPresent())
        {
            Task task = existingTask.get();
            
            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setCompleted(updatedTask.isCompleted());
            
            return Optional.of(task);
        }
        
        return Optional.empty();
    }
    
    public boolean deleteTask(Long id)
    {
        return tasks.removeIf(task -> task.getId().equals(id));
    }
}
