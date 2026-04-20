package com.iu.taskmasterpro.domain.usecase.task

import com.iu.taskmasterpro.data.model.Task
import com.iu.taskmasterpro.domain.repository.TaskRepository
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Use case for updating an existing task.
 * 
 * This use case encapsulates the business logic for updating tasks.
 * It handles validation and delegation to the repository.
 * 
 * @param repository The task repository for data persistence
 */
@Singleton
class UpdateTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    
    /**
     * Updates an existing task.
     * 
     * @param task The task object with updated data (must have valid ID)
     * @return Result containing the updated task or error
     */
    suspend operator fun invoke(task: Task): Result<Task> {
        // Validate input
        if (task.id.isBlank()) {
            return Result.failure(IllegalArgumentException("Task ID cannot be empty"))
        }
        
        if (task.title.isBlank()) {
            return Result.failure(IllegalArgumentException("Task title cannot be empty"))
        }
        
        if (task.title.length > 200) {
            return Result.failure(IllegalArgumentException("Task title too long (max 200 characters)"))
        }
        
        if (task.description.length > 1000) {
            return Result.failure(IllegalArgumentException("Task description too long (max 1000 characters)"))
        }
        
        // Delegate to repository
        return repository.updateTask(task)
    }
}
