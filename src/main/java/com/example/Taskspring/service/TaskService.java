package com.example.Taskspring.service; // Must be "service"

import com.example.Taskspring.models.TaskModel;
import java.util.List;
import java.util.Optional;

public interface TaskService {
    TaskModel createTask(TaskModel task);

    List<TaskModel> getAllTasks();

    Optional<TaskModel> getTaskById(Long id);

    TaskModel updateTask(Long id, TaskModel taskDetails);

    void deleteTask(Long id);
}