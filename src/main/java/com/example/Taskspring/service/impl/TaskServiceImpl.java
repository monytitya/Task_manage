package com.example.Taskspring.service.impl; // Must match the folder path

import com.example.Taskspring.models.TaskModel;
import com.example.Taskspring.repositories.TaskRepository;
import com.example.Taskspring.service.TaskService;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public TaskModel createTask(TaskModel task) {
        return taskRepository.save(task);
    }

    @Override
    public List<TaskModel> getAllTasks() {

        throw new UnsupportedOperationException("Unimplemented method 'getAllTasks'");
    }

    @Override
    public Optional<TaskModel> getTaskById(Long id) {

        throw new UnsupportedOperationException("Unimplemented method 'getTaskById'");
    }

    @Override
    public TaskModel updateTask(Long id, TaskModel taskDetails) {

        throw new UnsupportedOperationException("Unimplemented method 'updateTask'");
    }

    @Override
    public void deleteTask(Long id) {

        throw new UnsupportedOperationException("Unimplemented method 'deleteTask'");
    }

}