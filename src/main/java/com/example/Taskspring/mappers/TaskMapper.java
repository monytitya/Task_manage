package com.example.Taskspring.mappers;

import com.example.Taskspring.dto.task.TaskRequestDTO;
import com.example.Taskspring.dto.task.TaskResponseDTO;
import com.example.Taskspring.models.TaskModel;

public class TaskMapper {

    public static TaskModel toEntity(TaskRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        TaskModel task = new TaskModel();

        task.setTask(dto.getTask());
        task.setDes(dto.getDes());
        task.setDateline(dto.getDateline());
        task.setStatus(dto.getStatus());

        return task;
    }

    public static TaskResponseDTO toResponse(TaskModel task) {
        if (task == null) {
            return null;
        }

        TaskResponseDTO dto = new TaskResponseDTO();

        dto.setId(task.getId());
        dto.setTask(task.getTask());
        dto.setDes(task.getDes());
        dto.setDateline(task.getDateline());
        dto.setStatus(task.getStatus());
        dto.setImage(task.getImage());

        if (task.getImage() != null) {
            dto.setUrlimage("http://localhost:8080/" + task.getImage());
        }

        dto.setCreated_at(task.getCreated_at());
        dto.setUpdated_at(task.getUpdated_at());

        return dto;
    }
}