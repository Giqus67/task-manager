package dev.ddanylenko.taskmanager.task;

import com.fasterxml.jackson.annotation.JsonFormat;
import dev.ddanylenko.taskmanager.task.enums.TaskPriority;
import dev.ddanylenko.taskmanager.task.enums.TaskStatus;

import java.time.LocalDateTime;

public record Task(Long id,
                   Long creatorId,
                   Long assignedUserId,
                   TaskStatus taskStatus,
                   @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
                   LocalDateTime createDate,
                   @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
                   LocalDateTime deadline,
                   TaskPriority taskPriority) {
}
