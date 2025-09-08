package dev.ddanylenko.taskmanager.task;


import dev.ddanylenko.taskmanager.task.enums.TaskPriority;
import dev.ddanylenko.taskmanager.task.enums.TaskStatus;
import jakarta.persistence.EntityNotFoundException;
import org.hibernate.jdbc.TooManyRowsAffectedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class TaskService {
    private static final Logger log = LoggerFactory.getLogger(TaskService.class);
    private final TaskMapper taskMapper;
    private final TaskRepository taskRepository;

    public TaskService(TaskMapper taskMapper, TaskRepository taskRepository) {
        this.taskMapper = taskMapper;
        this.taskRepository = taskRepository;
    }

    public Task getTaskById(Long id) {
        checkId(id);
        log.info("Task found with id={}",id);
        Task task = taskMapper.EntityToRecord(checkId(id));
        return task;
    }

    public List<Task> getAllByFilter(TaskSearchFilter filter) {
        log.info("Getting all tasks by filter");
        int pageSize = filter.pageSize() != null ? filter.pageSize() : 10;
        int pageNumber = filter.pageNum() != null ? filter.pageNum() : 0;
        Pageable pageable = PageRequest.ofSize(pageSize).withPage(pageNumber);
        List<TaskEntity> listOfEntities = taskRepository.searchAllByFilter(filter.creatorId(), filter.assignmentUserId(), filter.status(), filter.taskPriority(), pageable);
        return listOfEntities.stream().map(taskMapper::EntityToRecord).toList();
    }

    public TaskEntity createTask(TaskDTO taskDTO) {
        Task task = taskMapper.TaskDtoToRecord(taskDTO);
        log.info("Creating new task={}", task);
        if(task.id() != null || task.taskStatus() != null){
            throw new IllegalArgumentException("Id or task status should be null!");
        }
        if(!task.deadline().isAfter(task.createDate())){
            throw new IllegalStateException("Deadline should be after crate date!");
        }
        TaskEntity taskToSave = taskMapper.TaskDtoToEntity(taskDTO);
        taskToSave.setTaskStatus(TaskStatus.CREATED);
        log.info("Saved task={}", taskToSave.toString());
        taskRepository.save(taskToSave);
        return taskToSave;
    }

    public TaskEntity updatedTask(Long id, Task task) {
        log.info("Updating task with id={}", id);
        TaskStatus status = task.taskStatus();
        if(task.id() != null){
            throw new IllegalArgumentException("Id should be null!");
        }
        if(checkId(id).getTaskStatus().equals(TaskStatus.DONE)){
            status = TaskStatus.IN_PROGRESS;
        }
        TaskEntity toUpdate = taskMapper.RecordToEntity(task);
        toUpdate.setId(id);
        toUpdate.setTaskStatus(status);
        taskRepository.save(toUpdate);
        return toUpdate;
    }

    public void deleteTask(Long id) {
        log.info("Deleting task with id={}", id);
        checkId(id);
        taskRepository.deleteById(id);
    }

    public TaskEntity startTask(Long id) {
        log.info("Changing status to task with id={}", id);
        TaskEntity task = checkId(id);
        if(task.getAssignedUserId() == null){
            throw new IllegalArgumentException("Assigned user id is null!");
        }
        List<TaskEntity> taskEntities = taskRepository.findUserTasksByStatus(task.getAssignedUserId(), TaskStatus.IN_PROGRESS);
        if(taskEntities.size() > 4){
            log.info("Too many rows! User can complete only five task in one time ! Expected={}, but comes={} ", 4, taskEntities.size());
            throw new TooManyRowsAffectedException("Too many rows! User can complete only five task in one time !", 4, taskEntities.size());
        }
        task.setTaskStatus(TaskStatus.IN_PROGRESS);
        taskRepository.save(task);
        return task;
    }
    public TaskEntity completeTask(Long id) {
        TaskEntity task = checkId(id);
        if(task.getAssignedUserId() == null || task.getDeadline() == null){
            throw new IllegalArgumentException("Assigned user id or deadline is null!");
        }
        task.setDoneDateTime(LocalDateTime.now());
        task.setTaskStatus(TaskStatus.DONE);
        taskRepository.save(task);
        return task;
    }

    private TaskEntity checkId(Long id){
        return taskRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Task with id= " + id + " not found!"));
    }

}
