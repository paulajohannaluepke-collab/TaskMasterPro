package com.iu.taskmasterpro.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.iu.taskmasterpro.data.database.AppDatabase
import com.iu.taskmasterpro.data.dao.TaskDao
import com.iu.taskmasterpro.data.dao.CategoryDao
import com.iu.taskmasterpro.data.repository.CategoryRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Singleton

/**
 * Dagger Hilt module for providing database-related dependencies.
 * 
 * This module configures the Room database and provides the necessary DAOs
 * for dependency injection throughout the application.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    /**
     * Provides the application-wide coroutine scope for database operations.
     * Uses SupervisorJob to prevent cancellation of one child coroutine from affecting others.
     */
    @Provides
    @Singleton
    fun provideApplicationScope(): CoroutineScope {
        return CoroutineScope(SupervisorJob())
    }
    
    /**
     * Provides the Room database instance.
     * 
     * @param context The application context
     * @param scope The coroutine scope for database operations
     * @return Singleton instance of AppDatabase
     */
    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context,
        scope: CoroutineScope
    ): AppDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "taskmaster_database"
        )
        .addCallback(object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                // Initialize default categories when database is created
                scope.launch {
                    try {
                        // Note: Cannot access DAOs here directly, need to use database instance
                        // This will be handled in the application startup
                    } catch (e: Exception) {
                        // Log error but continue
                        e.printStackTrace()
                    }
                }
            }
        })
        .fallbackToDestructiveMigration()
        .build()
    }
    
    /**
     * Provides the Task DAO for accessing task data.
     * 
     * @param database The Room database instance
     * @return TaskDao instance
     */
    @Provides
    fun provideTaskDao(database: AppDatabase): TaskDao {
        return database.taskDao()
    }
    
    /**
     * Provides the Category DAO for accessing category data.
     * 
     * @param database The Room database instance
     * @return CategoryDao instance
     */
    @Provides
    fun provideCategoryDao(database: AppDatabase): CategoryDao {
        return database.categoryDao()
    }
}
