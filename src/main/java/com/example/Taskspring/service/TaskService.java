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
import java.util.UUID;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskResponseDTO create(TaskRequestDTO dto) throws IOException {

        TaskModel task = TaskMapper.toEntity(dto);
        MultipartFile file = dto.getImage();
        if (file != null && !file.isEmpty()) {

            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();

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

    public static TaskResponseDTO saveTask(TaskRequestDTO taskRequestDTO) {
        throw new UnsupportedOperationException("Unimplemented method 'saveTask'");
    }

    public TaskResponseDTO createTask(TaskRequestDTO taskRequestDTO) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}