package com.example.Taskspring.dto;

import java.time.LocalDateTime;
import com.example.Taskspring.enums.TaskStatus;
import org.springframework.web.multipart.MultipartFile; // <--- MAKE SURE THIS IS HERE
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskRequestDTO {
    private String task;
    private String description;
    private LocalDateTime deadline;
    private TaskStatus status;
    private String imageUrl;
    private MultipartFile image; // This requires the import above
}