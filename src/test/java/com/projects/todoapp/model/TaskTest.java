package com.projects.todoapp.model;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TaskTest {
    @Test
    public void testSetAndGetTitleAndDone() {
        Task task = new Task();
        task.setTitle("Estudar Spring");
        task.setDone(true);

        Assertions.assertEquals("Estudar Spring", task.getTitle());
        Assertions.assertTrue(task.isDone());
    }
}
