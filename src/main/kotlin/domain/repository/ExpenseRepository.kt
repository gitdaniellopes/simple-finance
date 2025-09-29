package domain.repository

import domain.entities.ExpenseEntity

interface ExpenseRepository {
    suspend fun findAll(): List<ExpenseEntity>
    suspend fun findById(id: String): ExpenseEntity?
    suspend fun create(expenseEntity: ExpenseEntity): Boolean
    suspend fun update(expenseEntity: ExpenseEntity): Boolean
    suspend fun delete(id: String): Boolean
}