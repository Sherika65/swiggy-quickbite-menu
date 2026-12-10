
package com.example.swiggyquickbitemenu.data

import android.content.Context
import com.example.swiggyquickbitemenu.models.Restaurant
import com.example.swiggyquickbitemenu.models.Dish
import org.json.JSONObject

class MenuRepository(private val context: Context) {

    fun loadMenuJson(): String {
        return context.assets.open("menu.json")
            .bufferedReader()
            .use { it.readText() }
    }

    fun loadRestaurants(): List<Restaurant> {

        val jsonString = loadMenuJson()
        val jsonObject = JSONObject(jsonString)
        val jsonArray = jsonObject.getJSONArray("restaurants")

        val restaurants = mutableListOf<Restaurant>()

        for (i in 0 until jsonArray.length()) {

            val item = jsonArray.getJSONObject(i)

            val restaurant = Restaurant(
                id = item.getString("id"),
                name = item.getString("name"),
                cuisines = item.getJSONArray("cuisines").let { array ->
                    List(array.length()) { index ->
                        array.getString(index)
                    }
                },
                rating = item.getDouble("rating"),
                ratingCount = item.getString("ratingCount"),
                deliveryTimeMins = item.getString("deliveryTimeMins"),
                costForTwo = item.getInt("costForTwo"),
                area = item.getString("area"),
                imageUrl = item.getString("imageUrl"),
                isPureVeg = item.getBoolean("isPureVeg")
            )

            restaurants.add(restaurant)
        }

        return restaurants
    }

    fun loadDishes(restaurantId: String): List<Dish> {

        val jsonString = loadMenuJson()
        val jsonObject = JSONObject(jsonString)
        val jsonArray = jsonObject.getJSONArray("restaurants")

        val dishes = mutableListOf<Dish>()

        for (i in 0 until jsonArray.length()) {

            val restaurant = jsonArray.getJSONObject(i)

            if (restaurant.getString("id") == restaurantId) {

                val dishArray = restaurant.getJSONArray("dishes")

                for (j in 0 until dishArray.length()) {

                    val item = dishArray.getJSONObject(j)

                    val dish = Dish(
                        id = item.getString("id"),
                        name = item.getString("name"),
                        description = item.getString("description"),
                        pricePaise = item.getInt("pricePaise"),
                        isVeg = item.getBoolean("isVeg"),
                        isBestseller = item.getBoolean("isBestseller"),
                        rating = item.getDouble("rating"),
                        category = item.getString("category"),
                        imageUrl = item.getString("imageUrl")
                    )

                    dishes.add(dish)
                }

                break
            }
        }

        return dishes
    }
}
