package com.example.taskapi.task;

import java.time.Instant;
import java.util.UUID;

public class Task {
    private UUID id;
    private String title;
    private TaskStatus status;
    private Instant createdAt;

    public Task(UUID id, String title, TaskStatus status, Instant createdAt) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.createdAt = createdAt;
    }

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public TaskStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }

    public void setTitle(String title) { this.title = title; }
    public void setStatus(TaskStatus status) { this.status = status; }
}
