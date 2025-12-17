package com.example.taskapi.task.dto;

import com.example.taskapi.task.TaskStatus;

public class TaskUpdateRequest {
    private String title;
    private TaskStatus status;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }
}
