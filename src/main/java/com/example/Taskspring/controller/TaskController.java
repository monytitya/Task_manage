package com.example.Taskspring.controller;

import com.example.Taskspring.dto.task.TaskRequestDTO;
import com.example.Taskspring.dto.task.TaskResponseDTO;
import com.example.Taskspring.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public TaskResponseDTO create(@ModelAttribute TaskRequestDTO request) throws IOException {
        return taskService.create(request);
    }
}