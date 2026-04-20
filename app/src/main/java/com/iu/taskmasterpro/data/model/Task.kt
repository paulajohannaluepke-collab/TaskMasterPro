package com.iu.taskmasterpro.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index
import com.iu.taskmasterpro.data.model.Priority
import com.iu.taskmasterpro.data.model.TaskStatus
import kotlinx.parcelize.Parcelize
import android.os.Parcelable

/**
 * Entity representing a task in the TaskMaster Pro application.
 * 
 * This entity represents a single task that can be created, read, updated, and deleted
 * by users. Tasks can have various properties including title, description, priority,
 * category, due dates, and status.
 * 
 * @property id Unique identifier for the task
 * @property title The title/name of the task
 * @property description Detailed description of what needs to be done
 * @property dueDate Timestamp when the task is due (in milliseconds)
 * @property priority Priority level of the task (HIGH, MEDIUM, LOW)
 * @property categoryId Foreign key reference to the category
 * @property status Current status of the task (TODO, IN_PROGRESS, COMPLETED)
 * @property createdAt Timestamp when the task was created
 * @property updatedAt Timestamp when the task was last updated
 * @property reminderTime Timestamp when reminder should be shown
 * @property isCompleted Whether the task is marked as completed
 * @property tags List of tags associated with the task
 */
@Entity(
    tableName = "tasks",
    foreignKeys = [
        ForeignKey(
            entity = Category::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [
        Index(value = ["categoryId"]),
        Index(value = ["status"]),
        Index(value = ["priority"]),
        Index(value = ["dueDate"]),
        Index(value = ["createdAt"])
    ]
)
@Parcelize
data class Task(
    @PrimaryKey
    val id: String,
    
    val title: String,
    
    val description: String = "",
    
    val dueDate: Long? = null,
    
    val priority: Priority = Priority.MEDIUM,
    
    val categoryId: String? = null,
    
    val status: TaskStatus = TaskStatus.TODO,
    
    val createdAt: Long = System.currentTimeMillis(),
    
    val updatedAt: Long = System.currentTimeMillis(),
    
    val reminderTime: Long? = null,
    
    val isCompleted: Boolean = false,
    
    val tags: String = "" // Comma-separated tags
) : Parcelable {
    
    /**
     * Checks if the task is overdue based on current time and due date.
     * @return true if task is overdue, false otherwise
     */
    fun isOverdue(): Boolean {
        return dueDate?.let { it < System.currentTimeMillis() && !isCompleted } ?: false
    }
    
    /**
     * Checks if the task is due today.
     * @return true if task is due today, false otherwise
     */
    fun isDueToday(): Boolean {
        return dueDate?.let { isSameDay(it, System.currentTimeMillis()) } ?: false
    }
    
    /**
     * Checks if the task is due tomorrow.
     * @return true if task is due tomorrow, false otherwise
     */
    fun isDueTomorrow(): Boolean {
        val tomorrow = System.currentTimeMillis() + (24 * 60 * 60 * 1000)
        return dueDate?.let { isSameDay(it, tomorrow) } ?: false
    }
    
    /**
     * Gets the priority color resource based on priority level.
     * @return color resource ID
     */
    fun getPriorityColor(): Int {
        return when (priority) {
            Priority.HIGH -> android.R.color.holo_red_dark
            Priority.MEDIUM -> android.R.color.holo_orange_dark
            Priority.LOW -> android.R.color.holo_green_dark
        }
    }
    
    /**
     * Gets the status color resource based on task status.
     * @return color resource ID
     */
    fun getStatusColor(): Int {
        return when (status) {
            TaskStatus.TODO -> android.R.color.darker_gray
            TaskStatus.IN_PROGRESS -> android.R.color.holo_blue_dark
            TaskStatus.COMPLETED -> android.R.color.holo_green_dark
        }
    }
    
    /**
     * Helper function to check if two timestamps represent the same day.
     */
    private fun isSameDay(timestamp1: Long, timestamp2: Long): Boolean {
        val calendar1 = java.util.Calendar.getInstance().apply {
            timeInMillis = timestamp1
        }
        val calendar2 = java.util.Calendar.getInstance().apply {
            timeInMillis = timestamp2
        }
        
        return calendar1.get(java.util.Calendar.YEAR) == calendar2.get(java.util.Calendar.YEAR) &&
                calendar1.get(java.util.Calendar.DAY_OF_YEAR) == calendar2.get(java.util.Calendar.DAY_OF_YEAR)
    }
    
    /**
     * Creates a copy of this task with updated timestamp.
     */
    fun withUpdatedTimestamp(): Task {
        return this.copy(updatedAt = System.currentTimeMillis())
    }
    
    /**
     * Creates a copy of this task marked as completed.
     */
    fun markAsCompleted(): Task {
        return this.copy(
            status = TaskStatus.COMPLETED,
            isCompleted = true,
            updatedAt = System.currentTimeMillis()
        )
    }
    
    /**
     * Creates a copy of this task with updated status.
     */
    fun withStatus(newStatus: TaskStatus): Task {
        return this.copy(
            status = newStatus,
            isCompleted = (newStatus == TaskStatus.COMPLETED),
            updatedAt = System.currentTimeMillis()
        )
    }
}

/**
 * Enum representing the priority levels for tasks.
 */
enum class Priority {
    HIGH,
    MEDIUM,
    LOW
}

/**
 * Enum representing the possible statuses of a task.
 */
enum class TaskStatus {
    TODO,
    IN_PROGRESS,
    COMPLETED
}
