package com.iu.taskmasterpro.data.repository

import com.iu.taskmasterpro.data.dao.CategoryDao
import com.iu.taskmasterpro.data.model.Category
import com.iu.taskmasterpro.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of the CategoryRepository interface.
 * 
 * This class provides the concrete implementation for category-related data operations.
 * It uses the Room database through the CategoryDao and handles business logic
 * for category management including validation and default category protection.
 * 
 * @param categoryDao Data access object for category operations
 */
@Singleton
class CategoryRepositoryImpl @Inject constructor(
    private val categoryDao: CategoryDao
) : CategoryRepository {
    
    override fun getAllCategories(): Flow<List<Category>> {
        return categoryDao.getAllCategories()
    }
    
    override fun getUserCategories(): Flow<List<Category>> {
        return categoryDao.getUserCategories()
    }
    
    override fun getCategoryById(categoryId: String): Flow<Category?> {
        return kotlinx.coroutines.flow.flow {
            emit(categoryDao.getCategoryById(categoryId))
        }
    }
    
    override suspend fun createCategory(category: Category): Result<Category> {
        return try {
            // Validate category data
            validateCategory(category)
            
            // Check if category name already exists
            if (categoryDao.isCategoryNameExists(category.name)) {
                return Result.failure(IllegalArgumentException("Category with this name already exists"))
            }
            
            // Generate ID if not provided
            val categoryWithId = if (category.id.isBlank()) {
                val nextSortOrder = categoryDao.getNextSortOrder() ?: 0
                category.copy(
                    id = UUID.randomUUID().toString(),
                    sortOrder = nextSortOrder
                )
            } else {
                category
            }
            
            // Insert category
            categoryDao.insertCategory(categoryWithId)
            
            Result.success(categoryWithId)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun updateCategory(category: Category): Result<Category> {
        return try {
            // Validate category data
            validateCategory(category)
            
            // Check if category exists
            val existingCategory = categoryDao.getCategoryById(category.id)
                ?: return Result.failure(IllegalArgumentException("Category not found"))
            
            // Don't allow editing of system default categories name (can still change color/icon)
            if (existingCategory.isDefault && existingCategory.name != category.name) {
                return Result.failure(IllegalArgumentException("Cannot rename system default categories"))
            }
            
            // Check if new name conflicts with existing category (excluding this one)
            if (categoryDao.isCategoryNameExists(category.name, category.id)) {
                return Result.failure(IllegalArgumentException("Category with this name already exists"))
            }
            
            // Update with current timestamp
            val updatedCategory = category.copy(
                // Keep original creation time and default status
                createdAt = existingCategory.createdAt,
                isDefault = existingCategory.isDefault
            )
            
            // Update in database
            categoryDao.updateCategory(updatedCategory)
            
            Result.success(updatedCategory)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun deleteCategory(categoryId: String): Result<Unit> {
        return try {
            // Check if category exists
            val category = categoryDao.getCategoryById(categoryId)
                ?: return Result.failure(IllegalArgumentException("Category not found"))
            
            // Don't allow deletion of system default categories
            if (category.isDefault) {
                return Result.failure(IllegalArgumentException("Cannot delete system default categories"))
            }
            
            // Check if category has tasks (optional: you might want to handle this differently)
            // For now, we'll allow deletion even if there are tasks
            // The tasks will have their categoryId set to null
            
            // Delete from database
            categoryDao.deleteCategoryById(categoryId)
            
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override fun searchCategories(query: String): Flow<List<Category>> {
        return categoryDao.searchCategories(query)
    }
    
    override suspend fun getCategoryStatistics(): List<com.iu.taskmasterpro.data.dao.CategoryStatistics> {
        return categoryDao.getCategoryStatistics().first()
    }
    
    override suspend fun initializeDefaultCategories(): Result<Unit> {
        return try {
            // Check if default categories already exist
            val existingDefaults = categoryDao.getDefaultCategories()
            existingDefaults.collect { defaults ->
                if (defaults.isEmpty()) {
                    // Insert default categories
                    Category.DEFAULT_CATEGORIES.forEach { category ->
                        categoryDao.insertCategory(category)
                    }
                }
            }
            
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Validates category data before saving to database.
     * 
     * @param category The category to validate
     * @throws IllegalArgumentException if validation fails
     */
    private fun validateCategory(category: Category) {
        if (category.name.isBlank()) {
            throw IllegalArgumentException("Category name cannot be empty")
        }
        
        if (category.name.length > 50) {
            throw IllegalArgumentException("Category name too long (max 50 characters)")
        }
        
        if (!isValidColor(category.color)) {
            throw IllegalArgumentException("Invalid color format")
        }
        
        if (category.icon.isBlank()) {
            throw IllegalArgumentException("Category icon cannot be empty")
        }
        
        if (category.sortOrder < 0) {
            throw IllegalArgumentException("Sort order cannot be negative")
        }
    }
    
    /**
     * Validates that the color string is in a valid format.
     * Accepts hex colors (#RRGGBB or #RGB) and color names.
     * 
     * @param color The color string to validate
     * @return true if valid, false otherwise
     */
    private fun isValidColor(color: String): Boolean {
        // Check for hex color format
        if (color.startsWith("#")) {
            return when (color.length) {
                4 -> color.drop(1).all { it.isDigit() || it in 'a'..'f' || it in 'A'..'F' } // #RGB
                7 -> color.drop(1).all { it.isDigit() || it in 'a'..'f' || it in 'A'..'F' } // #RRGGBB
                else -> false
            }
        }
        
        // Check for common color names
        val validColors = setOf(
            "red", "green", "blue", "yellow", "orange", "purple", "pink",
            "brown", "gray", "black", "white", "cyan", "magenta", "lime",
            "navy", "teal", "olive", "maroon", "aqua", "silver"
        )
        
        return validColors.contains(color.lowercase())
    }
}
