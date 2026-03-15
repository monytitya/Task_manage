package com.example.Taskspring.service;

import com.example.Taskspring.dto.task.TaskRequestDTO;
import com.example.Taskspring.dto.task.TaskResponseDTO;
import com.example.Taskspring.mappers.TaskMapper;
import com.example.Taskspring.models.TaskModel;
import com.example.Taskspring.repository.TaskRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskResponseDTO createTask(TaskRequestDTO dto) throws IOException {

        TaskModel task = TaskMapper.toEntity(dto);

        MultipartFile file = dto.getImage();

        if (file != null && !file.isEmpty()) {

            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

            Path uploadPath = Paths.get("uploads");

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Files.copy(file.getInputStream(), uploadPath.resolve(fileName));

            task.setImage("uploads/" + fileName);
        }

        TaskModel savedTask = taskRepository.save(task);

        return TaskMapper.toResponse(savedTask);
    }

    // READ ALL
    public List<TaskResponseDTO> getAllTasks() {

        List<TaskModel> tasks = taskRepository.findAll();

        return tasks.stream()
                .map(TaskMapper::toResponse)
                .collect(Collectors.toList());
    }

    // UPDATE
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO dto) throws IOException {

        TaskModel task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTask(dto.getTask());
        task.setDes(dto.getDes());
        task.setDateline(dto.getDateline());
        task.setStatus(dto.getStatus());

        MultipartFile file = dto.getImage();

        if (file != null && !file.isEmpty()) {

            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

            Path uploadPath = Paths.get("uploads");

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Files.copy(file.getInputStream(), uploadPath.resolve(fileName));

            task.setImage("uploads/" + fileName);
        }

        TaskModel updatedTask = taskRepository.save(task);

        return TaskMapper.toResponse(updatedTask);
    }

    // DELETE
    public void deleteTask(Long id) {

        TaskModel task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        taskRepository.delete(task);
    }
}