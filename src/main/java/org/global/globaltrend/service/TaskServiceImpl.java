package org.global.globaltrend.service;

import org.global.globaltrend.exception.TaskNotFoundException;
import org.global.globaltrend.model.Task;
import org.global.globaltrend.repository.TaskRepository;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task createTask(String title) {
        long id = taskRepository.nextId();
        Task task = new Task(id, title.trim(), false, LocalDateTime.now().withNano(0));
        return taskRepository.save(task);
    }

    @Override
    public Task updateTaskStatus(long id, boolean completed) {
        Task existing = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        Task updated = new Task(existing.id(), existing.title(), completed, existing.createdAt());
        return taskRepository.save(updated);
    }

    @Override
    public void deleteTask(long id) {
        Task existing = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        taskRepository.deleteById(existing.id());
    }

    @Override
    public Task updateTaskTitle(long id , String title){
        taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        Task updated = new Task(id , title , false , LocalDateTime.now().withNano(0));
        return taskRepository.save(updated);
    }

}
