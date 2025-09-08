package dev.ddanylenko.taskmanager.task;

import org.apache.catalina.User;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public Task TaskDtoToRecord(TaskDTO taskDTO){
        return new Task(
                taskDTO.getId(),
                taskDTO.getCreatorId(),
                taskDTO.getAssignedUserId(),
                taskDTO.getTaskStatus(),
                taskDTO.getCreateDate(),
                taskDTO.getDeadline(),
                taskDTO.getDoneDateTime(),
                taskDTO.getTaskPriority()
        );
    }

    public TaskEntity RecordToEntity(Task task){
        return new TaskEntity(task.id(),
                task.creatorId(),
                task.assignedUserId(),
                task.taskStatus(),
                task.createDate(),
                task.deadline(),
                task.taskPriority(),
                task.doneDateTime());
    }

    public Task EntityToRecord(TaskEntity taskEntity){
        return new Task(
                taskEntity.getId(),
                taskEntity.getCreatorId(),
                taskEntity.getAssignedUserId(),
                taskEntity.getTaskStatus(),
                taskEntity.getCreateDate(),
                taskEntity.getDeadline(),
                taskEntity.getDoneDateTime(),
                taskEntity.getTaskPriority());
    }

    public TaskEntity TaskDtoToEntity(TaskDTO taskDTO){
        return new TaskEntity(
                taskDTO.getId(),
                taskDTO.getCreatorId(),
                taskDTO.getAssignedUserId(),
                taskDTO.getTaskStatus(),
                taskDTO.getCreateDate(),
                taskDTO.getDeadline(),
                taskDTO.getTaskPriority(),
                taskDTO.getDoneDateTime()
        );
    }

}
