package kr.ac.kumoh.s20220009.project_mongodb_backend.service

import kr.ac.kumoh.s20220009.project_mongodb_backend.model.Restaurant
import kr.ac.kumoh.s20220009.project_mongodb_backend.repository.RestaurantRepository
import org.springframework.stereotype.Service

@Service
class RestaurantService(
    private val repository: RestaurantRepository
) {
    fun getAllRestaurants(): List<Restaurant> = repository.findAll()
    fun getRestaurantById(id: String): Restaurant? = repository.findById(id).orElse(null)
    fun getRestaurantByName(name: String): List<Restaurant> = repository.findByName(name)
    fun getRestaurantByPlace(place: String): List<Restaurant> = repository.findByPlaceContaining(place)
    fun getRestaurantByFood(food: String): List<Restaurant> = repository.findByFood(food)
    fun getRestaurantByPlaceAndFood(place: String,food: String): List<Restaurant>
    = repository.findByPlaceContainingAndFood(place,food)
}