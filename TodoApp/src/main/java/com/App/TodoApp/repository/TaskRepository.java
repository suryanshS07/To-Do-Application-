package com.App.TodoApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.App.TodoApp.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long > {

    
} 