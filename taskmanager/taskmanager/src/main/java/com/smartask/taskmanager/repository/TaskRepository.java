package com.smartask.taskmanager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartask.taskmanager.entity.Task;

public interface TaskRepository extends JpaRepository<Task , Long> {
        List<Task> findByUserUserName(String username);


}
