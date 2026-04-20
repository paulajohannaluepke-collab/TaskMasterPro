package com.iu.taskmasterpro.domain.usecase.task

import com.iu.taskmasterpro.data.model.Priority
import com.iu.taskmasterpro.data.model.TaskStatus
import com.iu.taskmasterpro.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

// Additional use cases for completeness

@Singleton
class SearchTasksUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(query: String): Flow<List<com.iu.taskmasterpro.data.model.Task>> {
        return repository.searchTasks(query)
    }
}

@Singleton
class GetTasksByCategoryUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(categoryId: String): Flow<List<com.iu.taskmasterpro.data.model.Task>> {
        return repository.getTasksByCategory(categoryId)
    }
}

@Singleton
class GetTasksByStatusUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(status: TaskStatus): Flow<List<com.iu.taskmasterpro.data.model.Task>> {
        return repository.getTasksByStatus(status)
    }
}

@Singleton
class GetTasksByPriorityUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(priority: Priority): Flow<List<com.iu.taskmasterpro.data.model.Task>> {
        return repository.getTasksByPriority(priority)
    }
}

@Singleton
class GetOverdueTasksUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(): Flow<List<com.iu.taskmasterpro.data.model.Task>> {
        return repository.getOverdueTasks()
    }
}

@Singleton
class GetUpcomingTasksUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(daysAhead: Int = 7): Flow<List<com.iu.taskmasterpro.data.model.Task>> {
        return repository.getUpcomingTasks(daysAhead)
    }
}

@Singleton
class MarkTaskAsCompletedUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(taskId: String): Result<com.iu.taskmasterpro.data.model.Task> {
        return repository.markTaskAsCompleted(taskId)
    }
}
