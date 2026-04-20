package com.iu.taskmasterpro.domain.usecase.task

import com.iu.taskmasterpro.data.model.Task
import com.iu.taskmasterpro.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Use case for retrieving a specific task by its ID.
 * 
 * This use case encapsulates the business logic for fetching a single task
 * from the repository. It provides a clean interface for the presentation layer.
 * 
 * @param repository The task repository for data access
 */
@Singleton
class GetTaskByIdUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    
    /**
     * Retrieves a task by its ID.
     * 
     * @param taskId The ID of the task to retrieve
     * @return Flow emitting the task or null if not found
     */
    operator fun invoke(taskId: String): Flow<Task?> {
        if (taskId.isBlank()) {
            return kotlinx.coroutines.flow.flow { emit(null) }
        }
        
        return repository.getTaskById(taskId)
    }
}
