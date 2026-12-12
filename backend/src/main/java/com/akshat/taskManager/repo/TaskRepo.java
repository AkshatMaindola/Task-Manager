package com.akshat.taskManager.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akshat.taskManager.modules.Task;



public interface TaskRepo extends JpaRepository<Task , Integer> {

    
} 