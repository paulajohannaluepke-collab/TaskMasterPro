package com.iu.taskmasterpro.domain.repository

import com.iu.taskmasterpro.data.model.Category
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for category-related data operations.
 * 
 * This interface defines the contract for category data access and business logic.
 * It provides a clean separation between the data layer and the domain layer,
 * following the Repository pattern from Clean Architecture.
 * 
 * All operations return either Flow for reactive data streams or Results for
 * one-time operations that can succeed or fail.
 */
interface CategoryRepository {
    
    /**
     * Gets all categories including both user-created and default system categories.
     * 
     * @return Flow of all categories ordered by sort order and name
     */
    fun getAllCategories(): Flow<List<Category>>
    
    /**
     * Gets only user-created categories (excluding default system categories).
     * 
     * @return Flow of user-created categories
     */
    fun getUserCategories(): Flow<List<Category>>
    
    /**
     * Gets a specific category by its ID.
     * 
     * @param categoryId The ID of the category to retrieve
     * @return Flow emitting the category or null if not found
     */
    fun getCategoryById(categoryId: String): Flow<Category?>
    
    /**
     * Creates a new category in the database.
     * 
     * @param category The category to create (ID can be empty and will be generated)
     * @return Result containing the created category or error
     */
    suspend fun createCategory(category: Category): Result<Category>
    
    /**
     * Updates an existing category.
     * 
     * @param category The category to update (must have valid ID)
     * @return Result containing the updated category or error
     */
    suspend fun updateCategory(category: Category): Result<Category>
    
    /**
     * Deletes a category by its ID.
     * System default categories cannot be deleted.
     * 
     * @param categoryId The ID of the category to delete
     * @return Result indicating success or failure
     */
    suspend fun deleteCategory(categoryId: String): Result<Unit>
    
    /**
     * Searches categories by name.
     * 
     * @param query The search query
     * @return Flow of categories matching the query
     */
    fun searchCategories(query: String): Flow<List<Category>>
    
    /**
     * Gets category statistics including task counts.
     * 
     * @return List of CategoryStatistics with task counts and completion rates
     */
    suspend fun getCategoryStatistics(): List<com.iu.taskmasterpro.data.dao.CategoryStatistics>
    
    /**
     * Initializes default system categories if they don't exist.
     * This should be called when the app first starts.
     * 
     * @return Result indicating success or failure
     */
    suspend fun initializeDefaultCategories(): Result<Unit>
}
