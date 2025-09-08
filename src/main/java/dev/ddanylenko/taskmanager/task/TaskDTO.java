package dev.ddanylenko.taskmanager.task;

import com.fasterxml.jackson.annotation.JsonFormat;
import dev.ddanylenko.taskmanager.task.enums.TaskPriority;
import dev.ddanylenko.taskmanager.task.enums.TaskStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class TaskDTO {
    private Long id;
    @NotNull
    private Long creatorId;
    private Long assignedUserId;
    private TaskStatus taskStatus;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createDate;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @NotNull
    @Future
    private LocalDateTime deadline;
    @NotNull
    private TaskPriority taskPriority;
    LocalDateTime doneDateTime;

    public LocalDateTime getDoneDateTime() {
        return doneDateTime;
    }

    public Long getId() {
        return id;
    }

    public Long getCreatorId() {
        return creatorId;
    }

    public Long getAssignedUserId() {
        return assignedUserId;
    }

    public TaskStatus getTaskStatus() {
        return taskStatus;
    }

    public LocalDateTime getCreateDate() {
        return createDate;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public TaskPriority getTaskPriority() {
        return taskPriority;
    }
}
