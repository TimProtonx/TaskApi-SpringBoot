package com.example.taskapi.task;

import com.example.taskapi.common.NotFoundException;
import com.example.taskapi.task.dto.TaskCreateRequest;
import com.example.taskapi.task.dto.TaskResponse;
import com.example.taskapi.task.dto.TaskUpdateRequest;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TaskService {

    private final Map<UUID, Task> store = new ConcurrentHashMap<>();

    public TaskResponse create(TaskCreateRequest req) {
        UUID id = UUID.randomUUID();
        Task task = new Task(id, req.getTitle(), TaskStatus.OPEN, Instant.now());
        store.put(id, task);
        return toResponse(task);
    }

    public List<TaskResponse> list() {
        return store.values().stream()
                .sorted(Comparator.comparing(Task::getCreatedAt).reversed())
                .map(this::toResponse)
                .toList();
    }

    public TaskResponse get(UUID id) {
        Task task = store.get(id);
        if (task == null) throw new NotFoundException("Task not found: " + id);
        return toResponse(task);
    }

    public TaskResponse update(UUID id, TaskUpdateRequest req) {
        Task task = store.get(id);
        if (task == null) throw new NotFoundException("Task not found: " + id);

        if (req.getTitle() != null && !req.getTitle().isBlank()) {
            task.setTitle(req.getTitle());
        }
        if (req.getStatus() != null) {
            task.setStatus(req.getStatus());
        }
        return toResponse(task);
    }

    public void delete(UUID id) {
        if (store.remove(id) == null) throw new NotFoundException("Task not found: " + id);
    }

    private TaskResponse toResponse(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.getStatus(), task.getCreatedAt());
    }
}
