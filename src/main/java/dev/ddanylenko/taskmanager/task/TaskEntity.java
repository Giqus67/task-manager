package dev.ddanylenko.taskmanager.task;

import com.fasterxml.jackson.annotation.JsonFormat;
import dev.ddanylenko.taskmanager.task.enums.TaskPriority;
import dev.ddanylenko.taskmanager.task.enums.TaskStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Table
@Entity
public class TaskEntity {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "creatorId", nullable = false)
    private Long creatorId;

    @Column(name = "assignedUserId")
    private Long assignedUserId;

    @Enumerated(EnumType.STRING)
    @Column(name = "taskStatus")
    private TaskStatus taskStatus;

    @Column(name = "createDate")
    private LocalDateTime createDate;

    @Column(name = "deadline", nullable = false)
    private LocalDateTime deadline;

    @Enumerated(EnumType.STRING)
    @Column(name = "taskPriority", nullable = false)
    private TaskPriority taskPriority;

    @Column(name = "doneDateTime")
    LocalDateTime doneDateTime;
    public TaskEntity() {
    }

    public TaskEntity(Long id, Long creatorId, Long assignedUserId, TaskStatus taskStatus,
                      LocalDateTime createDate, LocalDateTime deadline, TaskPriority taskPriority, LocalDateTime doneDateTime) {
        this.id = id;
        this.creatorId = creatorId;
        this.assignedUserId = assignedUserId;
        this.taskStatus = taskStatus;
        this.createDate = createDate;
        this.deadline = deadline;
        this.taskPriority = taskPriority;
        this.doneDateTime = doneDateTime;
    }


    public LocalDateTime getDoneDateTime() {
        return doneDateTime;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCreatorId(Long creatorId) {
        this.creatorId = creatorId;
    }

    public void setAssignedUserId(Long assignedUserId) {
        this.assignedUserId = assignedUserId;
    }

    public void setTaskStatus(TaskStatus taskStatus) {
        this.taskStatus = taskStatus;
    }

    public void setCreateDate(LocalDateTime createDate) {
        this.createDate = createDate;
    }

    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    public void setTaskPriority(TaskPriority taskPriority) {
        this.taskPriority = taskPriority;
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

    public void setDoneDateTime(LocalDateTime doneDateTime) {
        this.doneDateTime = doneDateTime;
    }

    @Override
    public String toString() {
        return "TaskEntity{" +
                "id=" + id +
                ", creatorId=" + creatorId +
                ", assignedUserId=" + assignedUserId +
                ", taskStatus=" + taskStatus +
                ", createDate=" + createDate +
                ", deadline=" + deadline +
                ", taskPriority=" + taskPriority +
                ", doneDateTime=" + doneDateTime +
                '}';
    }
}
