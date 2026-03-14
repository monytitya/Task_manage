package com.example.Taskspring.dto.task;

import java.time.LocalDateTime;
import com.example.Taskspring.enums.TaskStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskRequestDTO {
    private String task;
    private String description;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime deadline;

    private TaskStatus status;
    private String imageUrl;
}