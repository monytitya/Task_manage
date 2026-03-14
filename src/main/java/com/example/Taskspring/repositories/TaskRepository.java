package com.example.Taskspring.repositories;

import com.example.Taskspring.models.TaskModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<TaskModel, Long> {
    // Basic CRUD methods like save(), findById(), deleteById() are included by
    // default
}