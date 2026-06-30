package com.projects.todoapp.service;

import com.projects.todoapp.model.Task;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

public class TaskService {
    private Map<Long, Task> tasks = new LinkedHashMap<>();
    private long nextId = 1L;

    public Task create(String title, String description, LocalDateTime dueDate) {
        Task task = new Task();
        task.setId(nextId++);
        task.setTitle(title);
        task.setDescription(description);
        task.setDueDate(dueDate);
        tasks.put(task.getId(), task);
        return task;
    }
}
