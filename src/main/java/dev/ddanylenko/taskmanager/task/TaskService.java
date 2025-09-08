package dev.ddanylenko.taskmanager.task;


import dev.ddanylenko.taskmanager.task.enums.TaskPriority;
import dev.ddanylenko.taskmanager.task.enums.TaskStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class TaskService {

    private static final Logger log = LoggerFactory.getLogger(TaskService.class);

    Map<Long, Task> tasks = Map.of(
            1L, new Task(1L, 1L, 3L, TaskStatus.CREATED, LocalDateTime.now(), LocalDateTime.now().plusDays(15), TaskPriority.LOW),
            2L, new Task(2L, 2L, 4L, TaskStatus.DONE, LocalDateTime.now().minusDays(10), LocalDateTime.now().minusDays(1), TaskPriority.HIGH),
            3L, new Task(3L, 1L, 3L, TaskStatus.IN_PROGRESS, LocalDateTime.now().minusDays(20), LocalDateTime.now().plusDays(5), TaskPriority.MEDIUM),
            4L, new Task(4L, 2L, 4L, TaskStatus.IN_PROGRESS, LocalDateTime.now().minusDays(5), LocalDateTime.now().plusDays(5), TaskPriority.HIGH),
            5L, new Task(5L, 2L, 5L, TaskStatus.IN_PROGRESS, LocalDateTime.now().minusDays(7), LocalDateTime.now().plusDays(15), TaskPriority.LOW));

    public Task getTaskById(Long id) {
        Task task = tasks.get(id);
        if(task == null) {
            throw new NoSuchElementException("Task with id= " + id + " not found");
        }
        log.info("Task found with id={}",id);
        return task;
    }

    public List<Task> getAllTasks() {
        log.info("Getting all tasks={} ", tasks.values());
        return tasks.values().stream().toList();
    }

    public Task createTask(Task task) {
    }

    public Task updatedTask(Long id) {
        return null;
    }
}
