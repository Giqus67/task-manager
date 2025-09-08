package dev.ddanylenko.taskmanager.task;

import dev.ddanylenko.taskmanager.task.enums.TaskPriority;
import dev.ddanylenko.taskmanager.task.enums.TaskStatus;

import java.time.LocalDateTime;

public record Task(Long id,
                   Long creatorId,
                   Long assignedUserId,
                   TaskStatus taskStatus,
                   LocalDateTime crateDate,
                   LocalDateTime deadline,
                   TaskPriority taskPriority) {
}
