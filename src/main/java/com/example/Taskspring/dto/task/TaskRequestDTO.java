package com.example.Taskspring.dto.task;

import com.example.Taskspring.enums.TaskStatus;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;
import java.time.LocalDateTime;

public class TaskRequestDTO {

    private String task;
    private String des;

    @DateTimeFormat(pattern = "yyyy-MM-dd['T'HH:mm:ss]")
    private LocalDateTime dateline;

    private TaskStatus status;

    private MultipartFile image;

    public TaskRequestDTO() {
    }

    // Full Constructor
    public TaskRequestDTO(String task, String des, LocalDateTime dateline, TaskStatus status, MultipartFile image) {
        this.task = task;
        this.des = des;
        this.dateline = dateline;
        this.status = status;
        this.image = image;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public String getDes() {
        return des;
    }

    public void setDes(String des) {
        this.des = des;
    }

    public LocalDateTime getDateline() {
        return dateline;
    }

    public void setDateline(LocalDateTime dateline) {
        this.dateline = dateline;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public MultipartFile getImage() {
        return image;
    }

    public void setImage(MultipartFile image) {
        this.image = image;
    }
}