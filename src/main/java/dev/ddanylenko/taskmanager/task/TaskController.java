package dev.ddanylenko.taskmanager.task;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private static final Logger log = LoggerFactory.getLogger(TaskController.class);

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable("id") Long id){
        log.info("Called method getTaskById with id={}", id);
        Task task = taskService.getTaskById(id);
        return ResponseEntity.status(200).body(task);
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(){
        log.info("Called method getAllTasks");
        List<Task> taskList = taskService.getAllTasks();
        return ResponseEntity.status(200).body(taskList);
    }

    @PostMapping()
    public ResponseEntity<TaskEntity> createTask(@RequestBody @Valid TaskDTO task){
        log.info("Called method createTask={}", task);
        TaskEntity createdTask = taskService.createTask(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskEntity> updateTask(@PathVariable("id") Long id, @RequestBody Task task){
        log.info("Called method updateTask with id={}", id);
        TaskEntity updatedTask = taskService.updatedTask(id, task);
        return ResponseEntity.status(HttpStatus.OK).body(updatedTask);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Task> deleteTask(@PathVariable("id") Long id){
        log.info("Called method deleteTask with id={}", id);
        taskService.deleteTask(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping("/{id}/start")
    public ResponseEntity<TaskEntity> startTask(@PathVariable("id") Long id){
        log.info("Called method start task with id={}", id);
        taskService.startTask(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<TaskEntity> completeTask(@PathVariable("id") Long id){
        log.info("Called method complete task with id={}", id);
        TaskEntity task =  taskService.completeTask(id);
        return ResponseEntity.status(HttpStatus.OK).body(task);
    }
}
