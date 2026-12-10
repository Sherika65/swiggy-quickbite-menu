

package com.example.swiggyquickbitemenu.models

data class Restaurant(
    val id: String,
    val name: String,
    val cuisines: List<String>,
    val rating: Double,
    val ratingCount: String,
    val deliveryTimeMins: String,
    val costForTwo: Int,
    val area: String,
    val imageUrl: String,
    val isPureVeg: Boolean
)
