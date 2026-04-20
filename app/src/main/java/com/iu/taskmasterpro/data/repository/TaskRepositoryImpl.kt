package com.iu.taskmasterpro.data.repository

import android.content.Context
import android.util.Log
import com.iu.taskmasterpro.data.dao.TaskDao
import com.iu.taskmasterpro.data.model.Task
import com.iu.taskmasterpro.data.model.Priority
import com.iu.taskmasterpro.data.model.TaskStatus
import com.iu.taskmasterpro.domain.repository.TaskRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of the TaskRepository interface.
 * 
 * This class provides the concrete implementation for task-related data operations.
 * It uses the Room database through the TaskDao and handles business logic
 * for task management including notifications and data validation.
 * 
 * @param taskDao Data access object for task operations
 * @param context Application context for system services
 * @param scope Coroutine scope for background operations
 */
@Singleton
class TaskRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao,
    private val context: Context,
    private val scope: CoroutineScope
) : TaskRepository {
    
    override fun getAllTasks(): Flow<List<Task>> {
        return taskDao.getAllTasks()
    }
    
    override fun getTaskById(taskId: String): Flow<Task?> {
        return kotlinx.coroutines.flow.flow {
            emit(taskDao.getTaskById(taskId))
        }
    }
    
    override suspend fun createTask(task: Task): Result<Task> {
        return try {
            // Validate task data
            validateTask(task)
            
            // Generate ID if not provided
            val taskWithId = if (task.id.isBlank()) {
                task.copy(id = UUID.randomUUID().toString())
            } else {
                task
            }
            
            // Insert task
            taskDao.insertTask(taskWithId)
            
            // Schedule notification if reminder time is set
            taskWithId.reminderTime?.let { reminderTime ->
                scheduleNotification(taskWithId, reminderTime)
            }
            
            Result.success(taskWithId)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun updateTask(task: Task): Result<Task> {
        return try {
            // Validate task data
            validateTask(task)
            
            // Update with current timestamp
            val updatedTask = task.withUpdatedTimestamp()
            
            // Update in database
            taskDao.updateTask(updatedTask)
            
            // Reschedule notification if reminder time changed
            updatedTask.reminderTime?.let { reminderTime ->
                scheduleNotification(updatedTask, reminderTime)
            }
            
            Result.success(updatedTask)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun deleteTask(taskId: String): Result<Unit> {
        return try {
            // Cancel any pending notifications
            cancelNotification(taskId)
            
            // Delete from database
            taskDao.deleteTaskById(taskId)
            
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override fun getTasksByCategory(categoryId: String): Flow<List<Task>> {
        return taskDao.getTasksByCategory(categoryId)
    }
    
    override fun getTasksByStatus(status: TaskStatus): Flow<List<Task>> {
        return taskDao.getTasksByStatus(status)
    }
    
    override fun getTasksByPriority(priority: Priority): Flow<List<Task>> {
        return taskDao.getTasksByPriority(priority)
    }
    
    override fun getOverdueTasks(): Flow<List<Task>> {
        return taskDao.getOverdueTasks(System.currentTimeMillis())
    }
    
    override fun getUpcomingTasks(daysAhead: Int): Flow<List<Task>> {
        return taskDao.getUpcomingTasks(System.currentTimeMillis(), daysAhead)
    }
    
    override fun searchTasks(query: String): Flow<List<Task>> {
        return taskDao.searchTasks(query)
    }
    
    override suspend fun markTaskAsCompleted(taskId: String): Result<Task> {
        return try {
            val task = taskDao.getTaskById(taskId)
                ?: return Result.failure(IllegalArgumentException("Task not found"))
            
            val completedTask = task.markAsCompleted()
            taskDao.updateTask(completedTask)
            
            // Cancel reminder since task is completed
            cancelNotification(taskId)
            
            Result.success(completedTask)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getTaskStatistics(): com.iu.taskmasterpro.data.dao.TaskStatistics {
        return taskDao.getTaskStatistics(System.currentTimeMillis())
    }
    
    override suspend fun deleteCompletedTasks(): Result<Int> {
        return try {
            // Cancel notifications for completed tasks
            val completedTasks = taskDao.getTasksByStatus(TaskStatus.COMPLETED)
            completedTasks.collect { tasks ->
                tasks.forEach { task ->
                    cancelNotification(task.id)
                }
            }
            
            val deletedCount = taskDao.deleteCompletedTasks()
            Result.success(deletedCount)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Validates task data before saving to database.
     * 
     * @param task The task to validate
     * @throws IllegalArgumentException if validation fails
     */
    private fun validateTask(task: Task) {
        if (task.title.isBlank()) {
            throw IllegalArgumentException("Task title cannot be empty")
        }
        
        if (task.title.length > 200) {
            throw IllegalArgumentException("Task title too long (max 200 characters)")
        }
        
        if (task.description.length > 1000) {
            throw IllegalArgumentException("Task description too long (max 1000 characters)")
        }
        
        if (task.dueDate != null && task.dueDate < 0) {
            throw IllegalArgumentException("Invalid due date")
        }
    }
    
    /**
     * Schedules a notification for the task reminder.
     * 
     * @param task The task for which to schedule notification
     * @param reminderTime The time when notification should be shown
     */
    private fun scheduleNotification(task: Task, reminderTime: Long) {
        scope.launch {
            try {
                // Implementation would use Android's AlarmManager
                // to schedule the notification
                // This is a placeholder for the actual implementation
                // scheduleTaskNotification(context, task, reminderTime)
                Log.d("TaskRepository", "Notification scheduled for task: ${task.id}")
            } catch (e: Exception) {
                // Log error but don't fail the operation
                Log.e("TaskRepository", "Failed to schedule notification", e)
            }
        }
    }
    
    /**
     * Cancels a scheduled notification for a task.
     * 
     * @param taskId The ID of the task whose notification should be cancelled
     */
    private fun cancelNotification(taskId: String) {
        scope.launch {
            try {
                // Implementation would use Android's AlarmManager
                // to cancel the scheduled notification
                // cancelTaskNotification(context, taskId)
                Log.d("TaskRepository", "Notification cancelled for task: $taskId")
            } catch (e: Exception) {
                // Log error but don't fail operation
                Log.e("TaskRepository", "Failed to cancel notification", e)
            }
        }
    }
}
