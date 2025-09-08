package dev.ddanylenko.taskmanager.task;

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
        try{
            Task task = taskService.getTaskById(id);
            return ResponseEntity.status(200).body(task);
        }catch (NoSuchElementException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(){
        log.info("Called method getAllTasks");
        List<Task> taskList = taskService.getAllTasks();
        return ResponseEntity.status(200).body(taskList);
    }

    @PostMapping()
    public ResponseEntity<TaskEntity> createTask(@RequestBody TaskDTO task){
        log.info("Called method createTask={}", task);
        try{
            TaskEntity createdTask = taskService.createTask(task);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
        }catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskEntity> updateTask(@PathVariable("id") Long id, @RequestBody Task task){
        log.info("Called method updateTask with id={}", id);
        try {
            TaskEntity updatedTask = taskService.updatedTask(id, task);
            return ResponseEntity.status(HttpStatus.OK).body(updatedTask);
        }catch (NoSuchElementException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Task> deleteTask(@PathVariable("id") Long id){
        log.info("Called method deleteTask with id={}", id);
        try {
            taskService.deleteTask(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }catch (NoSuchElementException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PostMapping("/{id}/start")
    public ResponseEntity<TaskEntity> startTask(@PathVariable("id") Long id){
        log.info("Called method start task with id={}", id);
        try{
            taskService.startTask(id);
            return ResponseEntity.status(HttpStatus.OK).build();
        }catch (NoSuchElementException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}
