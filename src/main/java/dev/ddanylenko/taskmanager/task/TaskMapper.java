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
                taskDTO.getTaskPriority()
        );
    }
}
