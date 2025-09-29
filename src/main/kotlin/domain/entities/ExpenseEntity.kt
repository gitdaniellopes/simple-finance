package domain.entities

import org.bson.BsonType
import org.bson.codecs.pojo.annotations.BsonId
import org.bson.codecs.pojo.annotations.BsonRepresentation
import org.bson.types.ObjectId
import java.time.LocalDateTime

data class ExpenseEntity(
    @BsonId
    @BsonRepresentation(BsonType.OBJECT_ID)
    val id: String = ObjectId.get().toString(),
    val title: String,
    val amount: Double,
    val createdAt: LocalDateTime,
    val categoryId: String,
)
