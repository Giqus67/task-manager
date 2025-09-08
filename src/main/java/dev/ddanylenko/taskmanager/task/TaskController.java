package dev.ddanylenko.taskmanager.task;

import dev.ddanylenko.taskmanager.task.enums.TaskPriority;
import dev.ddanylenko.taskmanager.task.enums.TaskStatus;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public ResponseEntity<List<Task>> getAllByFilter(
           @RequestParam(name = "creatorId", required = false) Long creatorId,
           @RequestParam(name = "assignmentUserId", required = false) Long assignmentUserId,
           @RequestParam(name = "status", required = false) TaskStatus status,
           @RequestParam(name = "taskPriority", required = false) TaskPriority taskPriority,
           @RequestParam(name = "pageSize", required = false) Integer pageSize,
           @RequestParam(name = "pageNum", required = false) Integer pageNum
    ){
        log.info("Called method getAllTasks");
        TaskSearchFilter taskSearchFilter = new TaskSearchFilter(creatorId, assignmentUserId, status, taskPriority, pageSize, pageNum);
        List<Task> taskList = taskService.getAllByFilter(taskSearchFilter);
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
