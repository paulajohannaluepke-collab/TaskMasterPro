package com.iu.taskmasterpro.data.dao

import androidx.room.*
import com.iu.taskmasterpro.data.model.Task
import com.iu.taskmasterpro.data.model.Priority
import com.iu.taskmasterpro.data.model.TaskStatus
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Task entities.
 * 
 * This interface provides methods for accessing and manipulating task data
 * in the local Room database. All operations are designed to work with
 * Kotlin coroutines and Flow for reactive programming.
 */
@Dao
interface TaskDao {
    
    /**
     * Inserts a new task into the database.
     * If a task with the same ID already exists, it will be replaced.
     * 
     * @param task The task to insert
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: Task)
    
    /**
     * Inserts multiple tasks into the database.
     * 
     * @param tasks List of tasks to insert
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTasks(tasks: List<Task>)
    
    /**
     * Updates an existing task in the database.
     * 
     * @param task The task to update
     * @return Number of rows affected
     */
    @Update
    suspend fun updateTask(task: Task): Int
    
    /**
     * Deletes a task from the database.
     * 
     * @param task The task to delete
     * @return Number of rows affected
     */
    @Delete
    suspend fun deleteTask(task: Task): Int
    
    /**
     * Deletes a task by its ID.
     * 
     * @param taskId The ID of the task to delete
     * @return Number of rows affected
     */
    @Query("DELETE FROM tasks WHERE id = :taskId")
    suspend fun deleteTaskById(taskId: String): Int
    
    /**
     * Deletes all tasks from the database.
     * 
     * @return Number of rows deleted
     */
    @Query("DELETE FROM tasks")
    suspend fun deleteAllTasks(): Int
    
    /**
     * Deletes all completed tasks.
     * 
     * @return Number of rows deleted
     */
    @Query("DELETE FROM tasks WHERE status = 'COMPLETED'")
    suspend fun deleteCompletedTasks(): Int
    
    /**
     * Gets a task by its ID.
     * 
     * @param taskId The ID of the task to retrieve
     * @return The task with the given ID, or null if not found
     */
    @Query("SELECT * FROM tasks WHERE id = :taskId")
    suspend fun getTaskById(taskId: String): Task?
    
    /**
     * Gets all tasks from the database as a Flow.
     * The Flow will emit new values whenever the task data changes.
     * 
     * @return Flow of all tasks ordered by creation date (newest first)
     */
    @Query("SELECT * FROM tasks ORDER BY createdAt DESC")
    fun getAllTasks(): Flow<List<Task>>
    
    /**
     * Gets all tasks ordered by priority and due date.
     * 
     * @return Flow of tasks ordered by priority (high to low) and due date
     */
    @Query("""
        SELECT * FROM tasks 
        ORDER BY 
            CASE priority 
                WHEN 'HIGH' THEN 1 
                WHEN 'MEDIUM' THEN 2 
                WHEN 'LOW' THEN 3 
            END,
            dueDate ASC,
            createdAt DESC
    """)
    fun getTasksByPriority(): Flow<List<Task>>
    
    /**
     * Gets tasks filtered by status.
     * 
     * @param status The status to filter by
     * @return Flow of tasks with the specified status
     */
    @Query("SELECT * FROM tasks WHERE status = :status ORDER BY createdAt DESC")
    fun getTasksByStatus(status: TaskStatus): Flow<List<Task>>
    
    /**
     * Gets tasks filtered by priority.
     * 
     * @param priority The priority to filter by
     * @return Flow of tasks with the specified priority
     */
    @Query("SELECT * FROM tasks WHERE priority = :priority ORDER BY createdAt DESC")
    fun getTasksByPriority(priority: Priority): Flow<List<Task>>
    
    /**
     * Gets tasks belonging to a specific category.
     * 
     * @param categoryId The ID of the category
     * @return Flow of tasks in the specified category
     */
    @Query("SELECT * FROM tasks WHERE categoryId = :categoryId ORDER BY createdAt DESC")
    fun getTasksByCategory(categoryId: String): Flow<List<Task>>
    
    /**
     * Gets tasks that are due today.
     * 
     * @param startOfDay Start of today in milliseconds
     * @param endOfDay End of today in milliseconds
     * @return Flow of tasks due today
     */
    @Query("""
        SELECT * FROM tasks 
        WHERE dueDate >= :startOfDay AND dueDate <= :endOfDay 
        ORDER BY dueDate ASC
    """)
    fun getTasksDueToday(startOfDay: Long, endOfDay: Long): Flow<List<Task>>
    
    /**
     * Gets tasks that are overdue.
     * 
     * @param currentTime Current time in milliseconds
     * @return Flow of overdue tasks
     */
    @Query("""
        SELECT * FROM tasks 
        WHERE dueDate < :currentTime AND status != 'COMPLETED' 
        ORDER BY dueDate ASC
    """)
    fun getOverdueTasks(currentTime: Long): Flow<List<Task>>
    
    /**
     * Gets tasks that are due within the next specified number of days.
     * 
     * @param currentTime Current time in milliseconds
     * @param daysAhead Number of days ahead to look
     * @return Flow of upcoming tasks
     */
    @Query("""
        SELECT * FROM tasks 
        WHERE dueDate >= :currentTime 
        AND dueDate <= :currentTime + (:daysAhead * 24 * 60 * 60 * 1000)
        AND status != 'COMPLETED'
        ORDER BY dueDate ASC
    """)
    fun getUpcomingTasks(currentTime: Long, daysAhead: Int = 7): Flow<List<Task>>
    
    /**
     * Gets tasks that match a search query.
     * Search is performed on title and description fields.
     * 
     * @param query The search query
     * @return Flow of tasks matching the query
     */
    @Query("""
        SELECT * FROM tasks 
        WHERE title LIKE '%' || :query || '%' 
        OR description LIKE '%' || :query || '%'
        OR tags LIKE '%' || :query || '%'
        ORDER BY createdAt DESC
    """)
    fun searchTasks(query: String): Flow<List<Task>>
    
    /**
     * Gets tasks that need reminders (have reminderTime set and are not completed).
     * 
     * @param currentTime Current time in milliseconds
     * @return Flow of tasks that need reminders
     */
    @Query("""
        SELECT * FROM tasks 
        WHERE reminderTime IS NOT NULL 
        AND reminderTime <= :currentTime 
        AND status != 'COMPLETED'
        ORDER BY reminderTime ASC
    """)
    fun getTasksNeedingReminders(currentTime: Long): Flow<List<Task>>
    
    /**
     * Gets task statistics for dashboard.
     * 
     * @return Flow of task statistics
     */
    @Query("""
        SELECT 
            COUNT(*) as total,
            COUNT(CASE WHEN status = 'COMPLETED' THEN 1 END) as completed,
            COUNT(CASE WHEN status = 'TODO' THEN 1 END) as todo,
            COUNT(CASE WHEN status = 'IN_PROGRESS' THEN 1 END) as inProgress,
            COUNT(CASE WHEN priority = 'HIGH' AND status != 'COMPLETED' THEN 1 END) as highPriority,
            COUNT(CASE WHEN dueDate < :currentTime AND status != 'COMPLETED' THEN 1 END) as overdue
        FROM tasks
    """)
    suspend fun getTaskStatistics(currentTime: Long = System.currentTimeMillis()): TaskStatistics
    
    /**
     * Updates the status of multiple tasks at once.
     * 
     * @param taskIds List of task IDs to update
     * @param newStatus The new status to set
     * @return Number of rows affected
     */
    @Query("UPDATE tasks SET status = :newStatus, updatedAt = :updateTime WHERE id IN (:taskIds)")
    suspend fun updateTaskStatuses(taskIds: List<String>, newStatus: TaskStatus, updateTime: Long = System.currentTimeMillis()): Int
    
    /**
     * Marks multiple tasks as completed.
     * 
     * @param taskIds List of task IDs to mark as completed
     * @return Number of rows affected
     */
    @Query("""
        UPDATE tasks 
        SET status = 'COMPLETED', isCompleted = 1, updatedAt = :updateTime 
        WHERE id IN (:taskIds)
    """)
    suspend fun markTasksAsCompleted(taskIds: List<String>, updateTime: Long = System.currentTimeMillis()): Int
}

/**
 * Data class representing task statistics.
 */
data class TaskStatistics(
    val total: Int,
    val completed: Int,
    val todo: Int,
    val inProgress: Int,
    val highPriority: Int,
    val overdue: Int
) {
    /**
     * Calculates the completion percentage.
     */
    fun getCompletionPercentage(): Float {
        return if (total > 0) (completed.toFloat() / total) * 100 else 0f
    }
    
    /**
     * Gets the number of active (not completed) tasks.
     */
    fun getActiveTasks(): Int {
        return total - completed
    }
}
