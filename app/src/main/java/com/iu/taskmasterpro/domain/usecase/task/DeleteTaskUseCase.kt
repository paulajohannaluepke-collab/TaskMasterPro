package com.iu.taskmasterpro.domain.usecase.task

import com.iu.taskmasterpro.domain.repository.TaskRepository
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Use case for deleting a task.
 * 
 * This use case encapsulates the business logic for deleting tasks.
 * It handles validation and delegation to the repository.
 * 
 * @param repository The task repository for data persistence
 */
@Singleton
class DeleteTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    
    /**
     * Deletes a task by its ID.
     * 
     * @param taskId The ID of the task to delete
     * @return Result indicating success or failure
     */
    suspend operator fun invoke(taskId: String): Result<Unit> {
        // Validate input
        if (taskId.isBlank()) {
            return Result.failure(IllegalArgumentException("Task ID cannot be empty"))
        }
        
        // Delegate to repository
        return repository.deleteTask(taskId)
    }
}
