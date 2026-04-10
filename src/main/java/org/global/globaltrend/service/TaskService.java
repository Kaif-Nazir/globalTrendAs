package org.global.globaltrend.service;

import org.global.globaltrend.model.Task;

import java.util.List;

public interface TaskService {
    List<Task> getAllTasks();

    Task createTask(String title);

    Task updateTaskStatus(long id, boolean completed);

    Task updateTaskTitle(long id , String title);

    void deleteTask(long id);

}
