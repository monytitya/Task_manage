package com.example.Taskspring.dto.task;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponseDTO {
    private Long id;
    private String task;
    private String description;
    private LocalDateTime deadline;
    private String status;
    private String imageUrl;
    private String image;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}