package org.global.globaltrend.repository;

import org.global.globaltrend.model.Task;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    List<Task> findAll();

    Task save(Task task);

    Optional<Task> findById(long id);

    void deleteById(long id);

    long nextId();
}
