package com.projects.todoapp.service;

import com.projects.todoapp.model.Task;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

public class TaskServiceTest {
    @Test
    public void create_shouldReturnTaskWithIdAndTitle() {
        TaskService taskService = new TaskService();
        LocalDateTime dueDate = LocalDateTime.now();
        Task task = taskService.create("Título X", "Descrição Y", dueDate);

        Assertions.assertEquals("Título X", task.getTitle());
        Assertions.assertNotNull(task.getId());
    }
}
