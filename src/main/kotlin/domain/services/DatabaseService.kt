package domain.services

import com.mongodb.ConnectionString
import com.mongodb.MongoClientSettings
import com.mongodb.ServerApi
import com.mongodb.ServerApiVersion
import com.mongodb.kotlin.client.coroutine.MongoClient

class DatabaseService {

    private val connectionString = "mongodb://localhost:27017/"
    private val serverApi = ServerApi.builder()
        .version(ServerApiVersion.V1)
        .build()

    private val settings = MongoClientSettings.builder()
        .applyConnectionString(ConnectionString(connectionString))
        .serverApi(serverApi)
        .build()

    private val mongoClient = MongoClient.create(settings)
    val database = mongoClient.getDatabase("expense_db")
}