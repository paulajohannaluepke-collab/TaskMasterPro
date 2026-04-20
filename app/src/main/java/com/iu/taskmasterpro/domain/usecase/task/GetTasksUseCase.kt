package com.iu.taskmasterpro.domain.usecase.task

import com.iu.taskmasterpro.data.model.Task
import com.iu.taskmasterpro.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Use case for retrieving all tasks.
 * 
 * This use case encapsulates the business logic for fetching all tasks
 * from the repository. It provides a clean interface for the presentation layer
 * to interact with task data without exposing repository details.
 * 
 * @param repository The task repository for data access
 */
@Singleton
class GetTasksUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    
    /**
     * Retrieves all tasks from the repository.
     * 
     * @return Flow emitting the list of all tasks ordered by creation date
     */
    operator fun invoke(): Flow<List<Task>> {
        return repository.getAllTasks()
    }
}
