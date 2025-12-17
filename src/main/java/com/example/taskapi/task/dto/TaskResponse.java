package com.example.taskapi.task.dto;

import com.example.taskapi.task.TaskStatus;
import java.time.Instant;
import java.util.UUID;

public class TaskResponse {
    private UUID id;
    private String title;
    private TaskStatus status;
    private Instant createdAt;

    public TaskResponse(UUID id, String title, TaskStatus status, Instant createdAt) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.createdAt = createdAt;
    }

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public TaskStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
}
