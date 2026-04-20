package com.iu.taskmasterpro.domain.repository

import com.iu.taskmasterpro.data.model.Task
import com.iu.taskmasterpro.data.model.Priority
import com.iu.taskmasterpro.data.model.TaskStatus
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for task-related data operations.
 * 
 * This interface defines the contract for task data access and business logic.
 * It provides a clean separation between the data layer and the domain layer,
 * following the Repository pattern from Clean Architecture.
 * 
 * All operations return either Flow for reactive data streams or Results for
 * one-time operations that can succeed or fail.
 */
interface TaskRepository {
    
    /**
     * Gets all tasks as a reactive Flow.
     * 
     * @return Flow of all tasks ordered by creation date (newest first)
     */
    fun getAllTasks(): Flow<List<Task>>
    
    /**
     * Gets a specific task by its ID.
     * 
     * @param taskId The ID of the task to retrieve
     * @return Flow emitting the task or null if not found
     */
    fun getTaskById(taskId: String): Flow<Task?>
    
    /**
     * Creates a new task in the database.
     * 
     * @param task The task to create (ID can be empty and will be generated)
     * @return Result containing the created task or error
     */
    suspend fun createTask(task: Task): Result<Task>
    
    /**
     * Updates an existing task.
     * 
     * @param task The task to update (must have valid ID)
     * @return Result containing the updated task or error
     */
    suspend fun updateTask(task: Task): Result<Task>
    
    /**
     * Deletes a task by its ID.
     * 
     * @param taskId The ID of the task to delete
     * @return Result indicating success or failure
     */
    suspend fun deleteTask(taskId: String): Result<Unit>
    
    /**
     * Gets tasks belonging to a specific category.
     * 
     * @param categoryId The ID of the category
     * @return Flow of tasks in the specified category
     */
    fun getTasksByCategory(categoryId: String): Flow<List<Task>>
    
    /**
     * Gets tasks filtered by their status.
     * 
     * @param status The status to filter by
     * @return Flow of tasks with the specified status
     */
    fun getTasksByStatus(status: TaskStatus): Flow<List<Task>>
    
    /**
     * Gets tasks filtered by their priority.
     * 
     * @param priority The priority to filter by
     * @return Flow of tasks with the specified priority
     */
    fun getTasksByPriority(priority: Priority): Flow<List<Task>>
    
    /**
     * Gets all overdue tasks (due date passed and not completed).
     * 
     * @return Flow of overdue tasks ordered by due date
     */
    fun getOverdueTasks(): Flow<List<Task>>
    
    /**
     * Gets tasks due within the specified number of days.
     * 
     * @param daysAhead Number of days ahead to look (default: 7)
     * @return Flow of upcoming tasks ordered by due date
     */
    fun getUpcomingTasks(daysAhead: Int = 7): Flow<List<Task>>
    
    /**
     * Searches tasks by title, description, or tags.
     * 
     * @param query The search query
     * @return Flow of tasks matching the query
     */
    fun searchTasks(query: String): Flow<List<Task>>
    
    /**
     * Marks a task as completed.
     * 
     * @param taskId The ID of the task to mark as completed
     * @return Result containing the updated task or error
     */
    suspend fun markTaskAsCompleted(taskId: String): Result<Task>
    
    /**
     * Gets task statistics for dashboard display.
     * 
     * @return TaskStatistics containing counts and metrics
     */
    suspend fun getTaskStatistics(): com.iu.taskmasterpro.data.dao.TaskStatistics
    
    /**
     * Deletes all completed tasks.
     * 
     * @return Result containing the number of deleted tasks or error
     */
    suspend fun deleteCompletedTasks(): Result<Int>
}
