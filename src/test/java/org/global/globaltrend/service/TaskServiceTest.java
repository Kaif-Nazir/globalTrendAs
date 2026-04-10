package org.global.globaltrend.service;

import org.global.globaltrend.exception.TaskNotFoundException;
import org.global.globaltrend.model.Task;
import org.global.globaltrend.repository.InMemoryTaskRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TaskServiceTest {

    private final TaskService taskService = new TaskServiceImpl(new InMemoryTaskRepository());

    @Test
    void createAndListTaskWorks() {
        Task created = taskService.createTask(" Buy milk ");

        assertEquals(1, created.id());
        assertEquals("Buy milk", created.title());
        assertFalse(created.completed());
        assertEquals(1, taskService.getAllTasks().size());
    }

    @Test
    void updateStatusWorks() {
        Task created = taskService.createTask("Task");
        Task updated = taskService.updateTaskStatus(created.id(), true);

        assertTrue(updated.completed());
    }

    @Test
    void deleteRemovesTask() {
        Task created = taskService.createTask("Task");
        taskService.deleteTask(created.id());

        assertEquals(0, taskService.getAllTasks().size());
    }

    @Test
    void updateMissingTaskThrowsNotFound() {
        assertThrows(TaskNotFoundException.class, () -> taskService.updateTaskStatus(999, true));
    }
}
