package infra.repository

import com.mongodb.client.model.Filters
import com.mongodb.client.model.Sorts
import domain.entities.ExpenseEntity
import domain.repository.ExpenseRepository
import domain.services.DatabaseService
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.toList
import org.bson.types.ObjectId

class ExpenseRepositoryImpl(
    databaseService: DatabaseService
) : ExpenseRepository {

    private val expenseCollection = databaseService.database.getCollection<ExpenseEntity>("expense")

    override suspend fun findAll(): List<ExpenseEntity> {
        return expenseCollection.find().sort(Sorts.ascending(ExpenseEntity::createdAt.name)).toList()
    }

    override suspend fun findById(id: String): ExpenseEntity? {
        val filter = Filters.eq("_id", ObjectId(id))
        return expenseCollection.find(filter).firstOrNull()
    }

    override suspend fun create(expenseEntity: ExpenseEntity): Boolean {
        return expenseCollection.insertOne(expenseEntity).wasAcknowledged()
    }

    override suspend fun update(expenseEntity: ExpenseEntity): Boolean {
        val filter = Filters.eq("_id", ObjectId(expenseEntity.id))
        val result = expenseCollection.replaceOne(filter, expenseEntity)
        return result.wasAcknowledged()
    }

    override suspend fun delete(id: String): Boolean {
        val filter = Filters.eq("_id", ObjectId(id))
        val result = expenseCollection.deleteOne(filter)
        return result.wasAcknowledged()
    }
}