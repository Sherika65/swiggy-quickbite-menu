
package com.example.swiggyquickbitemenu.models

data class Dish(
    val id: String,
    val name: String,
    val description: String,
    val pricePaise: Int,
    val isVeg: Boolean,
    val isBestseller: Boolean,
    val rating: Double?,
    val category: String,
    val imageUrl: String
)
