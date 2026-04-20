package com.iu.taskmasterpro.data.dao

import androidx.room.*
import com.iu.taskmasterpro.data.model.Category
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Category entities.
 * 
 * This interface provides methods for accessing and manipulating category data
 * in the local Room database. All operations are designed to work with
 * Kotlin coroutines and Flow for reactive programming.
 */
@Dao
interface CategoryDao {
    
    /**
     * Inserts a new category into the database.
     * If a category with the same ID already exists, it will be replaced.
     * 
     * @param category The category to insert
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategory(category: Category)
    
    /**
     * Inserts multiple categories into the database.
     * 
     * @param categories List of categories to insert
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategories(categories: List<Category>)
    
    /**
     * Updates an existing category in the database.
     * 
     * @param category The category to update
     * @return Number of rows affected
     */
    @Update
    suspend fun updateCategory(category: Category): Int
    
    /**
     * Deletes a category from the database.
     * 
     * @param category The category to delete
     * @return Number of rows affected
     */
    @Delete
    suspend fun deleteCategory(category: Category): Int
    
    /**
     * Deletes a category by its ID.
     * 
     * @param categoryId The ID of the category to delete
     * @return Number of rows affected
     */
    @Query("DELETE FROM categories WHERE id = :categoryId")
    suspend fun deleteCategoryById(categoryId: String): Int
    
    /**
     * Deletes all categories from the database.
     * 
     * @return Number of rows deleted
     */
    @Query("DELETE FROM categories")
    suspend fun deleteAllCategories(): Int
    
    /**
     * Deletes all non-default (user-created) categories.
     * 
     * @return Number of rows deleted
     */
    @Query("DELETE FROM categories WHERE isDefault = 0")
    suspend fun deleteUserCategories(): Int
    
    /**
     * Gets a category by its ID.
     * 
     * @param categoryId The ID of the category to retrieve
     * @return The category with the given ID, or null if not found
     */
    @Query("SELECT * FROM categories WHERE id = :categoryId")
    suspend fun getCategoryById(categoryId: String): Category?
    
    /**
     * Gets a category by its name.
     * 
     * @param name The name of the category to retrieve
     * @return The category with the given name, or null if not found
     */
    @Query("SELECT * FROM categories WHERE name = :name")
    suspend fun getCategoryByName(name: String): Category?
    
    /**
     * Gets all categories from the database as a Flow.
     * The Flow will emit new values whenever the category data changes.
     * 
     * @return Flow of all categories ordered by sort order
     */
    @Query("SELECT * FROM categories ORDER BY sortOrder ASC, name ASC")
    fun getAllCategories(): Flow<List<Category>>
    
    /**
     * Gets only user-created categories (excluding default system categories).
     * 
     * @return Flow of user-created categories
     */
    @Query("SELECT * FROM categories WHERE isDefault = 0 ORDER BY sortOrder ASC, name ASC")
    fun getUserCategories(): Flow<List<Category>>
    
    /**
     * Gets only default system categories.
     * 
     * @return Flow of default categories
     */
    @Query("SELECT * FROM categories WHERE isDefault = 1 ORDER BY sortOrder ASC, name ASC")
    fun getDefaultCategories(): Flow<List<Category>>
    
    /**
     * Gets categories that match a search query.
     * Search is performed on the name field.
     * 
     * @param query The search query
     * @return Flow of categories matching the query
     */
    @Query("SELECT * FROM categories WHERE name LIKE '%' || :query || '%' ORDER BY sortOrder ASC, name ASC")
    fun searchCategories(query: String): Flow<List<Category>>
    
    /**
     * Updates the sort order of a category.
     * 
     * @param categoryId The ID of the category to update
     * @param sortOrder The new sort order
     * @return Number of rows affected
     */
    @Query("UPDATE categories SET sortOrder = :sortOrder WHERE id = :categoryId")
    suspend fun updateCategorySortOrder(categoryId: String, sortOrder: Int): Int
    
    /**
     * Updates the name of a category.
     * 
     * @param categoryId The ID of the category to update
     * @param newName The new name for the category
     * @return Number of rows affected
     */
    @Query("UPDATE categories SET name = :newName WHERE id = :categoryId")
    suspend fun updateCategoryName(categoryId: String, newName: String): Int
    
    /**
     * Updates the color of a category.
     * 
     * @param categoryId The ID of the category to update
     * @param newColor The new color for the category
     * @return Number of rows affected
     */
    @Query("UPDATE categories SET color = :newColor WHERE id = :categoryId")
    suspend fun updateCategoryColor(categoryId: String, newColor: String): Int
    
    /**
     * Updates the icon of a category.
     * 
     * @param categoryId The ID of the category to update
     * @param newIcon The new icon for the category
     * @return Number of rows affected
     */
    @Query("UPDATE categories SET icon = :newIcon WHERE id = :categoryId")
    suspend fun updateCategoryIcon(categoryId: String, newIcon: String): Int
    
    /**
     * Gets the next available sort order for new categories.
     * 
     * @return The next sort order value
     */
    @Query("SELECT MAX(sortOrder) FROM categories")
    suspend fun getNextSortOrder(): Int?
    
    /**
     * Checks if a category name already exists.
     * 
     * @param name The name to check
     * @param excludeId Optional category ID to exclude from the check (for updates)
     * @return True if the name exists, false otherwise
     */
    @Query("""
        SELECT COUNT(*) > 0 
        FROM categories 
        WHERE name = :name 
        AND (:excludeId IS NULL OR id != :excludeId)
    """)
    suspend fun isCategoryNameExists(name: String, excludeId: String? = null): Boolean
    
    /**
     * Gets category usage statistics.
     * 
     * @return Flow of category usage statistics
     */
    @Query("""
        SELECT 
            c.id,
            c.name,
            c.color,
            c.icon,
            COUNT(t.id) as taskCount,
            COUNT(CASE WHEN t.status = 'COMPLETED' THEN 1 END) as completedCount
        FROM categories c
        LEFT JOIN tasks t ON c.id = t.categoryId
        GROUP BY c.id, c.name, c.color, c.icon
        ORDER BY c.sortOrder ASC, c.name ASC
    """)
    fun getCategoryStatistics(): Flow<List<CategoryStatistics>>
}

/**
 * Data class representing category statistics including task counts.
 */
data class CategoryStatistics(
    val id: String,
    val name: String,
    val color: String,
    val icon: String,
    val taskCount: Int,
    val completedCount: Int
) {
    /**
     * Calculates the completion percentage for this category.
     */
    fun getCompletionPercentage(): Float {
        return if (taskCount > 0) (completedCount.toFloat() / taskCount) * 100 else 0f
    }
    
    /**
     * Gets the number of active (not completed) tasks in this category.
     */
    fun getActiveTasks(): Int {
        return taskCount - completedCount
    }
}
