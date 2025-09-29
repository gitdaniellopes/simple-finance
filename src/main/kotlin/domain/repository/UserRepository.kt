package domain.repository

import domain.entities.UserEntity

interface UserRepository {

    suspend fun create(userEntity: UserEntity): Boolean
    suspend fun findByEmail(email: String): UserEntity?
}