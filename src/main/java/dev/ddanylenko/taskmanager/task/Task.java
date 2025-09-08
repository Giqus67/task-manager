package dev.ddanylenko.taskmanager.task;

import com.fasterxml.jackson.annotation.JsonFormat;
import dev.ddanylenko.taskmanager.task.enums.TaskPriority;
import dev.ddanylenko.taskmanager.task.enums.TaskStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;


import java.time.LocalDateTime;

public record Task(
        Long id,

        @NotNull
        Long creatorId,

        Long assignedUserId,

        TaskStatus taskStatus,

        LocalDateTime createDate,

        @NotNull
        @Future
        LocalDateTime deadline,
        LocalDateTime doneDateTime,
        @NotNull
        TaskPriority taskPriority) {

}
