package com.smartask.taskmanager.controller;

import java.util.List;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RestController;

import com.smartask.taskmanager.entity.Task;

import com.smartask.taskmanager.service.TaskService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
@RequestMapping("/task")
public class TaskController {

     private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
     @GetMapping
     public List<Task> getAll(){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
            return taskService.getTasks(username);
     }

     @PostMapping
     public Task create(@RequestBody Task task ) {
         String username = SecurityContextHolder.getContext().getAuthentication().getName();
         return taskService.createTask(task, username);
     }
     
     @DeleteMapping("/{id}")
     public void delete(@PathVariable Long id) {
         String username = SecurityContextHolder.getContext().getAuthentication().getName();
          taskService.deleteTask(id, username);;
     }
     
}
