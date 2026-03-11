package kr.ac.kumoh.s20220009.project_mongodb_backend.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "restaurant")
data class Restaurant(
    @Id val id: String? = null,
    val name: String,
    val place: String,
    val food: String,
    val rating: Double,
    val reviewCount: Int,
    val imageUrl: String,
)