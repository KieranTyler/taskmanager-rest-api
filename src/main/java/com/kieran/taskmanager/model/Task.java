/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kieran.taskmanager.model;

/**
 *
 * @author kieran.gordon
 */


public class Task 
{
    private String description;
    private String title;
    private Long id;
    private boolean completed;
    
    
    public Task()
    {
        
    }
    
    
    public Task(String description, String title, Long id, boolean completed)
    {
        this.description = description;
        this.title = title;
        this.id = id;
        this.completed = completed;
    }
    
    
    public String getDescription()
    {
        return description;
    }
    
    public void setDescription(String description)
    {
        this.description = description;
    }
    
    public String getTitle()
    {
        return title;
    }
    
    public void setTitle(String title)
    {
        this.title = title;
    }
    
    public Long getId()
    {
        return id;
    }
    
    public void setId(Long id)
    {
        this.id = id;
    }
    
    public boolean isCompleted() 
    {
        return completed;
    }
    
    public void setCompleted(boolean completed)
    {
        this.completed = completed;
    }
}
