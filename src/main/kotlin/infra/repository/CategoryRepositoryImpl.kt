package infra.repository

import com.mongodb.client.model.Filters
import domain.entities.CategoryEntity
import domain.repository.CategoryRepository
import domain.services.DatabaseService
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.toList
import org.bson.types.ObjectId

class CategoryRepositoryImpl(
    databaseService: DatabaseService
) : CategoryRepository {

    private val categoryCollection = databaseService.database.getCollection<CategoryEntity>("categories")

    override suspend fun findAll(): List<CategoryEntity> {
        return categoryCollection.find().toList()
    }

    override suspend fun findById(id: String): CategoryEntity? {
        val filter = Filters.eq("_id", ObjectId(id))
        return categoryCollection.find(filter).firstOrNull()
    }

    override suspend fun create(categoryEntity: CategoryEntity): Boolean {
        return categoryCollection.insertOne(categoryEntity).wasAcknowledged()
    }

    override suspend fun update(categoryEntity: CategoryEntity): Boolean {
        val filter = Filters.eq("_id", ObjectId(categoryEntity.id))
        val result = categoryCollection.replaceOne(filter, categoryEntity)
        return result.wasAcknowledged()
    }

    override suspend fun delete(id: String): Boolean {
        val filter = Filters.eq("_id", ObjectId(id))
        val result = categoryCollection.deleteOne(filter)
        return result.wasAcknowledged()
    }
}