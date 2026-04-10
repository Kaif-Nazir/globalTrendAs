package org.global.globaltrend.repository;

import org.global.globaltrend.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryTaskRepository implements TaskRepository {

    private final Map<Long, Task> tasksById = new HashMap<>();
    private long idCounter = 0;

    @Override
    public List<Task> findAll() {
        List<Task> tasks = new ArrayList<>(tasksById.values());
        tasks.sort(Comparator.comparing(task -> task.createdAt()));
        return tasks;
    }

    @Override
    public Task save(Task task) {
        tasksById.put(task.id(), task);
        return task;
    }

    @Override
    public Optional<Task> findById(long id) {
        return Optional.ofNullable(tasksById.get(id));
    }

    @Override
    public void deleteById(long id) {
        tasksById.remove(id);
    }

    @Override
    public long nextId() {
        idCounter += 1;
        return idCounter;
    }
}
