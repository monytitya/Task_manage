package com.example.Taskspring.controller;

import com.example.Taskspring.dto.task.TaskRequestDTO;
import com.example.Taskspring.dto.task.TaskResponseDTO;
import com.example.Taskspring.service.TaskService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.io.IOException;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping(value = "/create", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public TaskResponseDTO create(@ModelAttribute @Valid TaskRequestDTO taskRequestDTO) throws IOException {
        // This calls your service to handle the file saving and DB storage
        return taskService.createTask(taskRequestDTO);
    }
}