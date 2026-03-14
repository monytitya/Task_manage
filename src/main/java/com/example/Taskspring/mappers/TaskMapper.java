package com.example.Taskspring.mappers;

import com.example.Taskspring.dto.TaskDto;
import com.example.Taskspring.dto.task.TaskRequestDTO;
import com.example.Taskspring.models.TaskModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    TaskDto toDto(TaskModel model);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "created_at", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "image", ignore = true)
    TaskModel toEntity(TaskRequestDTO dto);
}