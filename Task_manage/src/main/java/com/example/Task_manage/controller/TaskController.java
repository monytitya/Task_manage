package com.example.Task_manage.controller;

import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import com.example.Task_manage.dto.task.TaskRequestDTO;
import com.example.Task_manage.dto.task.TaskResponseDTO;
import com.example.Taskspring.service.TaskService;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // CREATE TASK
    @PostMapping
    public TaskResponseDTO createTask(@RequestBody TaskRequestDTO dto) throws IOException {
        return taskService.createTask(dto);
    }

    // GET ALL TASKS
    @GetMapping
    public List<TaskResponseDTO> getAllTasks() {
        return taskService.getAllTasks();
    }

    // UPDATE TASK
    @PutMapping("/{id}")
    public TaskResponseDTO updateTask(
            @PathVariable Long id,
            @ModelAttribute TaskRequestDTO dto) throws IOException {

        return taskService.updateTask(id, dto);
    }

    // DELETE TASK
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {

        taskService.deleteTask(id);

        return "Task deleted successfully";
    }
}