package com.iu.taskmasterpro.domain.usecase.task

import com.iu.taskmasterpro.data.model.Task
import com.iu.taskmasterpro.domain.repository.TaskRepository
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Use case for creating a new task.
 * 
 * This use case encapsulates the business logic for creating new tasks.
 * It handles validation, ID generation, and delegation to the repository.
 * 
 * @param repository The task repository for data persistence
 */
@Singleton
class CreateTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    
    /**
     * Creates a new task with the provided data.
     * 
     * @param title The title of the task (required)
     * @param description The description of the task (optional)
     * @param categoryId The ID of the category (optional)
     * @param priority The priority level (default: MEDIUM)
     * @param dueDate The due date in milliseconds (optional)
     * @param reminderTime The reminder time in milliseconds (optional)
     * @param tags List of tags for the task (optional)
     * @return Result containing the created task or error
     */
    suspend operator fun invoke(
        title: String,
        description: String = "",
        categoryId: String? = null,
        priority: com.iu.taskmasterpro.data.model.Priority = com.iu.taskmasterpro.data.model.Priority.MEDIUM,
        dueDate: Long? = null,
        reminderTime: Long? = null,
        tags: List<String> = emptyList()
    ): Result<Task> {
        // Validate input
        if (title.isBlank()) {
            return Result.failure(IllegalArgumentException("Task title cannot be empty"))
        }
        
        if (title.length > 200) {
            return Result.failure(IllegalArgumentException("Task title too long (max 200 characters)"))
        }
        
        if (description.length > 1000) {
            return Result.failure(IllegalArgumentException("Task description too long (max 1000 characters)"))
        }
        
        // Create task object
        val task = Task(
            id = UUID.randomUUID().toString(),
            title = title.trim(),
            description = description.trim(),
            categoryId = categoryId,
            priority = priority,
            dueDate = dueDate,
            reminderTime = reminderTime,
            tags = tags.joinToString(",").trim(),
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis()
        )
        
        // Delegate to repository
        return repository.createTask(task)
    }
    
    /**
     * Creates a new task from a Task object.
     * 
     * @param task The task object to create (ID can be empty and will be generated)
     * @return Result containing the created task or error
     */
    suspend operator fun invoke(task: Task): Result<Task> {
        return repository.createTask(task)
    }
}
