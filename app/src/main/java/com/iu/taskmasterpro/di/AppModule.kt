package com.iu.taskmasterpro.di

import android.content.Context
import com.iu.taskmasterpro.data.repository.TaskRepositoryImpl
import com.iu.taskmasterpro.data.repository.CategoryRepositoryImpl
import com.iu.taskmasterpro.domain.repository.TaskRepository
import com.iu.taskmasterpro.domain.repository.CategoryRepository
import com.iu.taskmasterpro.domain.usecase.task.*
import com.iu.taskmasterpro.domain.usecase.category.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides
    @Singleton
    fun provideTaskRepository(
        taskDao: com.iu.taskmasterpro.data.dao.TaskDao,
        @ApplicationContext context: Context,
        scope: CoroutineScope
    ): TaskRepository {
        return TaskRepositoryImpl(taskDao, context, scope)
    }
    
    @Provides
    @Singleton
    fun provideCategoryRepository(
        categoryDao: com.iu.taskmasterpro.data.dao.CategoryDao
    ): CategoryRepository {
        return CategoryRepositoryImpl(categoryDao)
    }
    
    // Only basic task use cases for now
    @Provides
    @Singleton
    fun provideGetTasksUseCase(repository: TaskRepository): GetTasksUseCase {
        return GetTasksUseCase(repository)
    }
    
    @Provides
    @Singleton
    fun provideGetTaskByIdUseCase(repository: TaskRepository): GetTaskByIdUseCase {
        return GetTaskByIdUseCase(repository)
    }
    
    @Provides
    @Singleton
    fun provideCreateTaskUseCase(repository: TaskRepository): CreateTaskUseCase {
        return CreateTaskUseCase(repository)
    }
    
    @Provides
    @Singleton
    fun provideUpdateTaskUseCase(repository: TaskRepository): UpdateTaskUseCase {
        return UpdateTaskUseCase(repository)
    }
    
    @Provides
    @Singleton
    fun provideDeleteTaskUseCase(repository: TaskRepository): DeleteTaskUseCase {
        return DeleteTaskUseCase(repository)
    }
    
    // Basic category use cases
    @Provides
    @Singleton
    fun provideGetCategoriesUseCase(repository: CategoryRepository): GetCategoriesUseCase {
        return GetCategoriesUseCase(repository)
    }
    
    @Provides
    @Singleton
    fun provideCreateCategoryUseCase(repository: CategoryRepository): CreateCategoryUseCase {
        return CreateCategoryUseCase(repository)
    }
}
