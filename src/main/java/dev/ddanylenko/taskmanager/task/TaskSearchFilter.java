package dev.ddanylenko.taskmanager.task;

import dev.ddanylenko.taskmanager.task.enums.TaskPriority;
import dev.ddanylenko.taskmanager.task.enums.TaskStatus;

public record TaskSearchFilter(Long creatorId, Long assignmentUserId, TaskStatus status, TaskPriority taskPriority, Integer pageSize, Integer pageNum) {
}
