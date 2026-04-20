package com.iu.taskmasterpro.presentation.main

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.iu.taskmasterpro.domain.usecase.task.GetTasksUseCase
import com.iu.taskmasterpro.domain.usecase.task.CreateTaskUseCase
import com.iu.taskmasterpro.data.model.Task
import com.iu.taskmasterpro.data.model.Priority
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the MainActivity.
 * 
 * This ViewModel manages the state and business logic for the main dashboard screen.
 * It handles loading task statistics, recent tasks, and quick task creation.
 * 
 * @param getTasksUseCase Use case for retrieving all tasks
 * @param createTaskUseCase Use case for creating new tasks
 */
@HiltViewModel
class MainViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase,
    private val createTaskUseCase: CreateTaskUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()
    
    private val _quickTaskTitle = MutableStateFlow("")
    val quickTaskTitle: StateFlow<String> = _quickTaskTitle.asStateFlow()
    
    init {
        loadDashboardData()
    }
    
    /**
     * Loads all necessary data for the dashboard.
     */
    private fun loadDashboardData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            try {
                getTasksUseCase().collect { allTasks ->
                    val todayTasks = allTasks.filter { it.isDueToday() }
                    val weekTasks = allTasks.filter { 
                        it.dueDate?.let { dueDate ->
                            val weekFromNow = System.currentTimeMillis() + (7 * 24 * 60 * 60 * 1000)
                            dueDate <= weekFromNow && !it.isCompleted
                        } ?: false
                    }
                    val overdueTasks = allTasks.filter { it.isOverdue() && !it.isCompleted }
                    
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        todayTaskCount = todayTasks.size,
                        weekTaskCount = weekTasks.size,
                        recentTasks = allTasks.filter { !it.isCompleted }.take(10),
                        overdueTasks = overdueTasks
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
    
    /**
     * Updates the quick task title.
     */
    fun updateQuickTaskTitle(title: String) {
        _quickTaskTitle.value = title
    }
    
    /**
     * Creates a quick task with the current title.
     */
    fun createQuickTask() {
        val title = _quickTaskTitle.value.trim()
        if (title.isBlank()) {
            _uiState.value = _uiState.value.copy(
                error = "Task title cannot be empty"
            )
            return
        }
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isCreatingTask = true)
            
            try {
                createTaskUseCase(
                    title = title,
                    priority = Priority.MEDIUM
                ).onSuccess { _task ->
                    _quickTaskTitle.value = ""
                    _uiState.value = _uiState.value.copy(
                        isCreatingTask = false,
                        taskCreated = true
                    )
                    // Reload dashboard data
                    loadDashboardData()
                }.onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isCreatingTask = false,
                        error = exception.message
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isCreatingTask = false,
                    error = e.message
                )
            }
        }
    }
    
    /**
     * Marks a task as completed.
     */
    fun markTaskAsCompleted(taskId: String) {
        viewModelScope.launch {
            try {
                // This would need a use case for updating task status
                // For now, just reload the data
                Log.d("MainViewModel", "Marking task as completed: $taskId")
                loadDashboardData()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message
                )
            }
        }
    }
    
    /**
     * Clears any error messages.
     */
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
    
    /**
     * Clears the task created flag.
     */
    fun clearTaskCreated() {
        _uiState.value = _uiState.value.copy(taskCreated = false)
    }
}

/**
 * UI state for the main screen.
 */
data class MainUiState(
    val isLoading: Boolean = false,
    val isCreatingTask: Boolean = false,
    val todayTaskCount: Int = 0,
    val weekTaskCount: Int = 0,
    val recentTasks: List<Task> = emptyList(),
    val overdueTasks: List<Task> = emptyList(),
    val error: String? = null,
    val taskCreated: Boolean = false
)
