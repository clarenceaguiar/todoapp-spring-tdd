package com.projects.todoapp.model;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TaskTest {
    @Test
    public void testSetAndGetTitleAndDone() {
        Task task = new Task();
        task.setTitle("Estudar Spring");
        task.setDone(true);

        Assertions.assertEquals(task.getTitle(), "Estudar Spring");
        Assertions.assertTrue(task.isDone());
    }
}
