package domain.repository

import domain.entities.CategoryEntity

interface CategoryRepository {
    suspend fun findAll(): List<CategoryEntity>
    suspend fun findById(id: String): CategoryEntity?
    suspend fun create(categoryEntity: CategoryEntity): Boolean
    suspend fun update(categoryEntity: CategoryEntity): Boolean
    suspend fun delete(id: String): Boolean
}