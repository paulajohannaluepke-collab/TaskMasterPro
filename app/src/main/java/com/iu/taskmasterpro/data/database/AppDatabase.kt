package com.iu.taskmasterpro.data.database

import androidx.room.*
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import com.iu.taskmasterpro.data.model.Task
import com.iu.taskmasterpro.data.model.Category
import com.iu.taskmasterpro.data.dao.TaskDao
import com.iu.taskmasterpro.data.dao.CategoryDao

/**
 * Room database for the TaskMaster Pro application.
 * 
 * This database provides access to all data entities and DAOs for the application.
 * It includes automatic migration support and pre-population of default categories.
 * 
 * @property taskDao Data access object for Task entities
 * @property categoryDao Data access object for Category entities
 */
@Database(
    entities = [
        Task::class,
        Category::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    
    /**
     * Provides access to Task-related database operations.
     */
    abstract fun taskDao(): TaskDao
    
    /**
     * Provides access to Category-related database operations.
     */
    abstract fun categoryDao(): CategoryDao
    
    /**
     * Callback for database creation and opening.
     * Used to pre-populate the database with default categories.
     */
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        /**
         * Gets the singleton instance of the database.
         * 
         * @param context The application context
         * @param scope Coroutine scope for database operations
         * @return The singleton database instance
         */
        fun getDatabase(
            context: android.content.Context,
            scope: CoroutineScope
        ): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "taskmaster_database"
                )
                .addCallback(DatabaseCallback(scope))
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
        
        /**
         * Database callback for pre-populating default data.
         */
        private class DatabaseCallback(
            private val scope: CoroutineScope
        ) : RoomDatabase.Callback() {
            
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    scope.launch {
                        populateDatabase(database)
                    }
                }
            }
        }
        
        /**
         * Populates the database with default categories.
         */
        private suspend fun populateDatabase(database: AppDatabase) {
            val categoryDao = database.categoryDao()
            
            // Insert default categories
            Category.DEFAULT_CATEGORIES.forEach { category ->
                categoryDao.insertCategory(category)
            }
        }
    }
}

/**
 * Type converters for Room database.
 * Handles conversion of custom types to/from database primitives.
 */
class Converters {
    
    /**
     * Converts a list of strings to a comma-separated string for storage.
     */
    @TypeConverter
    fun fromStringList(value: List<String>): String {
        return value.joinToString(",")
    }
    
    /**
     * Converts a comma-separated string back to a list of strings.
     */
    @TypeConverter
    fun toStringList(value: String): List<String> {
        return if (value.isBlank()) emptyList() else value.split(",")
    }
    
    /**
     * Converts a Priority enum to its string representation.
     */
    @TypeConverter
    fun fromPriority(priority: com.iu.taskmasterpro.data.model.Priority): String {
        return priority.name
    }
    
    /**
     * Converts a string back to Priority enum.
     */
    @TypeConverter
    fun toPriority(priority: String): com.iu.taskmasterpro.data.model.Priority {
        return com.iu.taskmasterpro.data.model.Priority.valueOf(priority)
    }
    
    /**
     * Converts a TaskStatus enum to its string representation.
     */
    @TypeConverter
    fun fromTaskStatus(status: com.iu.taskmasterpro.data.model.TaskStatus): String {
        return status.name
    }
    
    /**
     * Converts a string back to TaskStatus enum.
     */
    @TypeConverter
    fun toTaskStatus(status: String): com.iu.taskmasterpro.data.model.TaskStatus {
        return com.iu.taskmasterpro.data.model.TaskStatus.valueOf(status)
    }
}
