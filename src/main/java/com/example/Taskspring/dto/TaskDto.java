package com.example.Taskspring.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskDto {
    private Long id;
    private String task;
    private String description;
    private String deadline;
    private String status;
    private String image;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}