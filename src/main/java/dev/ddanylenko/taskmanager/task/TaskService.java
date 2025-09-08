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
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private static AtomicLong counter = new AtomicLong(1);
    private static final Logger log = LoggerFactory.getLogger(TaskService.class);
    private final TaskMapper taskMapper;

    Map<Long, Task> tasks = new HashMap<>();

    public TaskService(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    public Task getTaskById(Long id) {
        checkId(id);
        log.info("Task found with id={}",id);
        return tasks.get(id);
    }

    public List<Task> getAllTasks() {
        log.info("Getting all tasks={} ", tasks.values());
        return tasks.values().stream().toList();
    }

    public Task createTask(TaskDTO taskDTO) {
        Task task = taskMapper.TaskDtoToRecord(taskDTO);
        log.info("Creating new task={}", task);
        if(task.id() != null || task.taskStatus() != null){
            throw new IllegalArgumentException("Id or task status should be null!");
        }
        if(!task.deadline().isAfter(task.createDate())){
            throw new IllegalArgumentException("Deadline should be after crate date!");
        }
        Task taskToSave = new Task(
                counter.getAndIncrement(),
                task.creatorId(),
                task.assignedUserId(),
                TaskStatus.CREATED,
                task.createDate(),
                task.deadline(),
                task.taskPriority()
        );
        log.info("Saved task={}", taskToSave);
        tasks.put(taskToSave.id(), taskToSave);
        return taskToSave;
    }

    public Task updatedTask(Long id, Task task) {
        log.info("Updating task with id={}", id);
        TaskStatus status = task.taskStatus();
        if(task.id() != null){
            throw new IllegalArgumentException("Id or task status should be null!");
        }
        if(tasks.get(id).taskStatus().equals(TaskStatus.DONE)){
            status = TaskStatus.IN_PROGRESS;
        }
        checkId(id);
        Task toUpdate = new Task(
                id,
                task.creatorId(),
                task.assignedUserId(),
                status,
                task.createDate(),
                task.deadline(),
                task.taskPriority()
        );
        tasks.put(id, toUpdate);
        return toUpdate;
    }

    public void deleteTask(Long id) {
        log.info("Deleting task with id={}", id);
        checkId(id);
        tasks.remove(id);
    }

    private void checkId(Long id){
        if(!tasks.containsKey(id)) {
            throw new NoSuchElementException("Task with id= " + id + " not found!");
        }
    }
}
