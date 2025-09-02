package com.smartask.taskmanager.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartask.taskmanager.entity.Task;
import com.smartask.taskmanager.entity.User;
import com.smartask.taskmanager.repository.TaskRepository;
import com.smartask.taskmanager.repository.UserRepository;

@Service
public class TaskService {
    @Autowired private TaskRepository taskRepository;
    @Autowired private UserRepository userRepository;

    public List<Task> getTasks(String username){
        return taskRepository.findByUserUserName(username);
    }

    public Task createTask(Task task, String username){
        User user = userRepository.findByUserName(username).orElseThrow();
        task.setUser(user);
        return taskRepository.save(task);
    }

    public void deleteTask(Long id, String username){
        Task task = taskRepository.findById(id).orElseThrow();
        if(!task.getUser().getUserName().equals(username)){
            throw new RuntimeException("forbidden");
        }
        taskRepository.delete(task);
    }
        

}
