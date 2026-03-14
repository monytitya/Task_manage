package com.example.Taskspring.mappers;

import com.example.Taskspring.dto.TaskDto;
import com.example.Taskspring.models.TaskModel;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.format.DateTimeFormatter;

@Component
public class TaskMapper {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public TaskDto toDto(TaskModel task) {
        if (task == null)
            return null;

        TaskDto dto = new TaskDto();

        dto.setId(task.getId());
        dto.setTask(task.getTask());
        dto.setDescription(task.getDescription());
        dto.setImage(task.getImage());

        if (task.getDeadline() != null) {
            dto.setDeadline(task.getDeadline().format(FORMATTER));
        }

        if (task.getStatus() != null) {
            dto.setStatus(task.getStatus().name());
        }

        if (task.getCreated_at() != null) {
            dto.setCreatedAt(((Timestamp) task.getCreated_at()).toLocalDateTime());
        }

        if (task.getUpdatedAt() != null) {
            dto.setUpdatedAt(task.getUpdatedAt().toLocalDateTime());
        }

        return dto;
    }
}