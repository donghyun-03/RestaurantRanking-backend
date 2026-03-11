package kr.ac.kumoh.s20220009.project_mongodb_backend.repository

import kr.ac.kumoh.s20220009.project_mongodb_backend.model.Restaurant

import org.springframework.data.mongodb.repository.MongoRepository

interface RestaurantRepository : MongoRepository<Restaurant, String> {
    fun findByName(name: String): List<Restaurant>
    fun findByPlaceContaining(place: String): List<Restaurant>
    fun findByFood(food: String): List<Restaurant>
    fun findByPlaceContainingAndFood(place: String,food: String): List<Restaurant>
}