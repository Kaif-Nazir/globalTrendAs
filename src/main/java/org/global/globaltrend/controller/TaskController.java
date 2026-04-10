package org.global.globaltrend.controller;

import jakarta.validation.Valid;
import org.global.globaltrend.dto.request.CreateTaskRequest;
import org.global.globaltrend.dto.request.UpdateTaskStatusRequest;
import org.global.globaltrend.dto.response.DeleteTaskResponse;
import org.global.globaltrend.model.Task;
import org.global.globaltrend.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getTasks() {
        return taskService.getAllTasks();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task createTask(@Valid @RequestBody CreateTaskRequest request) {
        return taskService.createTask(request.title());
    }

    @PatchMapping("/{id}")
    public Task updateTaskStatus(@PathVariable long id, @Valid @RequestBody UpdateTaskStatusRequest request) {
        return taskService.updateTaskStatus(id, request.completed());
    }

    @PatchMapping("/title/{id}")
    public Task updateTaskTitle(@PathVariable long id, @Valid @RequestBody CreateTaskRequest request) {
        return taskService.updateTaskTitle(id, request.title());
    }

    @DeleteMapping("/{id}")
    public DeleteTaskResponse deleteTask(@PathVariable long id) {
        taskService.deleteTask(id);
        return new DeleteTaskResponse("Task deleted", id);
    }
}
