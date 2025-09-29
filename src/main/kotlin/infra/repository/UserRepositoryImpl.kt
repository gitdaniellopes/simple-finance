package infra.repository

import com.mongodb.client.model.Filters
import domain.entities.UserEntity
import domain.repository.UserRepository
import domain.services.DatabaseService
import kotlinx.coroutines.flow.firstOrNull

class UserRepositoryImpl(
    databaseService: DatabaseService
) : UserRepository {

    private val usersCollection = databaseService.database.getCollection<UserEntity>("users")

    override suspend fun create(userEntity: UserEntity): Boolean {
        return usersCollection.insertOne(userEntity).wasAcknowledged()
    }

    override suspend fun findByEmail(email: String): UserEntity? {
        val filter = Filters.eq(UserEntity::email.name, email)
        return usersCollection.find(filter).firstOrNull()
    }
}