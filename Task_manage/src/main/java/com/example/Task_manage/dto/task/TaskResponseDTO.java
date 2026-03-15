package com.example.Task_manage.dto.task;

import com.example.Taskspring.enums.TaskStatus;
import java.time.LocalDateTime;

public class TaskResponseDTO {

    private Long id;
    private String task;
    private String des;
    private LocalDateTime dateline;
    private TaskStatus status;
    private String image;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
    private String Urlimage;

    // Getter & Setter for id
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // Getter & Setter for task
    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    // Getter & Setter for des
    public String getDes() {
        return des;
    }

    public void setDes(String des) {
        this.des = des;
    }

    // Getter & Setter for dateline
    public LocalDateTime getDateline() {
        return dateline;
    }

    public void setDateline(LocalDateTime dateline) {
        this.dateline = dateline;
    }

    // Getter & Setter for status
    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    // Getter & Setter for image
    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    // Getter & Setter for createdAt
    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreatedAt(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    // Getter & Setter for updatedAt
    public LocalDateTime getUpdatedAt() {
        return updated_at;
    }

    public void setUpdatedAt(LocalDateTime updated_at) {
        this.updated_at = updated_at;
    }
}