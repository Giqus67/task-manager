package dev.ddanylenko.taskmanager.task;

import dev.ddanylenko.taskmanager.task.enums.TaskPriority;
import dev.ddanylenko.taskmanager.task.enums.TaskStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, Long> {

    @Query("""
        SELECT t FROM TaskEntity t
        WHERE t.assignedUserId = :userId AND t.taskStatus = :taskStatus
""")
    public List<TaskEntity> findUserTasksByStatus(@Param("userId") Long userId, @Param("taskStatus") TaskStatus taskStatus);
    @Query("""
       SELECT t FROM TaskEntity t
       WHERE (:creatorId IS NULL OR t.creatorId = :creatorId) AND (:assignmentUserId IS NULL OR t.assignedUserId = :assignmentUserId)
       AND (:taskStatus IS NULL OR t.taskStatus = :taskStatus) AND (:taskPriority IS NULL OR t.taskPriority = :taskPriority)
""")
    List<TaskEntity> searchAllByFilter(@Param("creatorId") Long creatorId,
                                       @Param("assignmentUserId") Long assignmentUserId,
                                       @Param("taskStatus") TaskStatus taskStatus,
                                       @Param("taskPriority") TaskPriority taskPriority,
                                       Pageable pageable);
}
