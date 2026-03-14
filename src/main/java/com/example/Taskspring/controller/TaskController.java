package com.example.Taskspring.controller;

import com.example.Taskspring.dto.TaskDto;
import com.example.Taskspring.dto.task.TaskRequestDTO;
import com.example.Taskspring.models.TaskModel;
import com.example.Taskspring.service.TaskService;
import com.example.Taskspring.mappers.TaskMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TaskController() {
        this.taskService = null;
        this.taskMapper = null;
    }

    @PostMapping
    public ResponseEntity<TaskDto> createTask(@RequestBody TaskRequestDTO taskRequestDTO) {

        TaskModel taskModel = taskMapper.toEntity(taskRequestDTO);

        TaskModel savedTask = taskService.createTask(taskModel);

        return new ResponseEntity<>(taskMapper.toDto(savedTask), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskDto>> getAllTasks() {
        List<TaskModel> tasks = taskService.getAllTasks();
        List<TaskDto> dtos = tasks.stream()
                .map(taskMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskDto> getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id)
                .map(task -> ResponseEntity.ok(taskMapper.toDto(task)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}