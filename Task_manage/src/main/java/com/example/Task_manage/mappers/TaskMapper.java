package com.example.Task_manage.mappers;

import com.example.Task_manage.dto.task.TaskRequestDTO;
import com.example.Task_manage.dto.task.TaskResponseDTO;
import com.example.Task_manage.models.TaskModel;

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
        dto.setUrlimage("http://localhost:8080/" + task.getImage());
        dto.setCreated_at(task.getCreated_at());
        dto.setUpdated_at(task.getUpdated_at());

        return dto;
    }
}