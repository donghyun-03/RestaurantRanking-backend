package kr.ac.kumoh.s20220009.project_mongodb_backend.controller

import kr.ac.kumoh.s20220009.project_mongodb_backend.model.Restaurant
import kr.ac.kumoh.s20220009.project_mongodb_backend.service.RestaurantService
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/restaurants")
@CrossOrigin(origins = ["http://localhost:5173"])
class RestaurantController(private val service: RestaurantService
) {
    @GetMapping
    fun getAllRestaurants(): List<Restaurant> = service.getAllRestaurants()

    @GetMapping("/{id}")
    fun getRestaurantById(@PathVariable id: String): Restaurant? = service.getRestaurantById(id)

    @GetMapping("/name/{name}")
    fun getRestaurantByName(@PathVariable name: String): List<Restaurant>? = service.getRestaurantByName((name))

    @GetMapping("/place/{place}")
    fun getRestaurantByRegion(@PathVariable place: String): List<Restaurant>? = service.getRestaurantByPlace((place))

    @GetMapping("/food/{food}")
    fun getRestaurantByFood(@PathVariable food: String): List<Restaurant>? = service.getRestaurantByFood((food))

    @GetMapping("/placeandfood/{place}/{food}")
    fun getRestaurantByPlaceAndFood(@PathVariable place: String,@PathVariable food: String): List<Restaurant>?
    = service.getRestaurantByPlaceAndFood(place,food)
}