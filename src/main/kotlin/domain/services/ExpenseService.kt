package domain.services

import application.mappers.toExpenseEntity
import application.mappers.toExpenseResponse
import application.mappers.toUpdateEntity
import application.payloads.requests.CreateUpdateExpenseRequest
import application.payloads.responses.ExpenseResponse
import application.payloads.responses.SimpleResponse
import domain.repository.CategoryRepository
import domain.repository.ExpenseRepository

class ExpenseService(
    private val expenseRepository: ExpenseRepository,
    private val categoryRepository: CategoryRepository
) {
    suspend fun findAll(): List<ExpenseResponse> {
        return expenseRepository.findAll().map { it.toExpenseResponse() }
    }

    suspend fun findById(id: String): ExpenseResponse? {
        val expenseEntity = expenseRepository.findById(id)
        return expenseEntity?.toExpenseResponse()
    }

    suspend fun create(createUpdateExpenseRequest: CreateUpdateExpenseRequest): SimpleResponse {

        categoryRepository.findById(createUpdateExpenseRequest.categoryId) ?: return SimpleResponse(
            false, "Categoria não encontrada."
        )

        val expenseEntity = createUpdateExpenseRequest.toExpenseEntity()
        val result = expenseRepository.create(expenseEntity)
        return if (result) {
            SimpleResponse(true, "Despesa cadastrada com sucesso!")
        } else {
            SimpleResponse(false, "Erro ao cadastrar a despesa")
        }
    }

    suspend fun update(id: String, createUpdateExpenseRequest: CreateUpdateExpenseRequest): SimpleResponse {
        val expenseEntity = expenseRepository.findById(id) ?: return SimpleResponse(false, "Despesa não encontrada")
        val updatedExpense = createUpdateExpenseRequest.toUpdateEntity(expenseEntity)
        return if (expenseRepository.update(updatedExpense)) SimpleResponse(true, "Despesa atualizada com sucesso!")
        else SimpleResponse(false, "Erro ao atualizar despesa")
    }

    suspend fun delete(id: String): SimpleResponse {
        val expenseEntity = expenseRepository.findById(id) ?: return SimpleResponse(false, "Despesa não encontrada")
        val result = expenseRepository.delete(expenseEntity.id)
        return if (result) SimpleResponse(true, "Despesa deletada com sucesso!")
        else SimpleResponse(false, "Erro ao deletar a despesa")
    }
}