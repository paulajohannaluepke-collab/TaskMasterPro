package com.iu.taskmasterpro.domain.usecase.category

import com.iu.taskmasterpro.data.model.Category
import com.iu.taskmasterpro.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GetCategoriesUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    operator fun invoke(): Flow<List<Category>> {
        return repository.getAllCategories()
    }
}

@Singleton
class GetCategoryByIdUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    operator fun invoke(categoryId: String): Flow<Category?> {
        return repository.getCategoryById(categoryId)
    }
}

@Singleton
class CreateCategoryUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    suspend operator fun invoke(category: Category): Result<Category> {
        return repository.createCategory(category)
    }
}

@Singleton
class UpdateCategoryUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    suspend operator fun invoke(category: Category): Result<Category> {
        return repository.updateCategory(category)
    }
}

@Singleton
class DeleteCategoryUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    suspend operator fun invoke(categoryId: String): Result<Unit> {
        return repository.deleteCategory(categoryId)
    }
}

@Singleton
class SearchCategoriesUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    operator fun invoke(query: String): Flow<List<Category>> {
        return repository.searchCategories(query)
    }
}
