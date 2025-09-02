package com.smartask.taskmanager.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartask.taskmanager.entity.User;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByUserName(String userName);
        
}

