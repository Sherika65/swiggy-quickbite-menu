
package com.example.swiggyquickbitemenu.state

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class CartItem(
    val dishId: String,
    val restaurantId: String,
    val restaurantName: String,
    val quantity: Int
)

class CartManager(context: Context) {

    private val preferences = context.getSharedPreferences(
        "quickbite.cart.v1",
        Context.MODE_PRIVATE
    )

    fun getCartItems(): List<CartItem> {
        val json = preferences.getString("cart_items", "[]") ?: "[]"
        val array = JSONArray(json)
        val items = mutableListOf<CartItem>()

        for (i in 0 until array.length()) {
            val item = array.getJSONObject(i)

            items.add(
                CartItem(
                    dishId = item.getString("dishId"),
                    restaurantId = item.getString("restaurantId"),
                    restaurantName = item.getString("restaurantName"),
                    quantity = item.getInt("quantity")
                )
            )
        }

        return items
    }

    private fun saveCart(items: List<CartItem>) {
        val array = JSONArray()

        items.forEach { item ->
            val objectItem = JSONObject()
            objectItem.put("dishId", item.dishId)
            objectItem.put("restaurantId", item.restaurantId)
            objectItem.put("restaurantName", item.restaurantName)
            objectItem.put("quantity", item.quantity)
            array.put(objectItem)
        }

        preferences.edit()
            .putString("cart_items", array.toString())
            .apply()
    }

    fun addToCart(
        dishId: String,
        restaurantId: String,
        restaurantName: String
    ): Boolean {

        val items = getCartItems()

        if (items.isNotEmpty() &&
            items.first().restaurantId != restaurantId
        ) {
            return false
        }

        val existingItem = items.find { it.dishId == dishId }

        if (existingItem != null) {
            val updatedItems = items.map { item ->
                if (item.dishId == dishId) {
                    item.copy(quantity = (item.quantity + 1).coerceAtMost(10))
                } else {
                    item
                }
            }
            saveCart(updatedItems)
        } else {
            saveCart(
                items + CartItem(
                    dishId,
                    restaurantId,
                    restaurantName,
                    1
                )
            )
        }

        return true
    }

    fun updateQuantity(dishId: String, quantity: Int) {
        val items = getCartItems()

        if (quantity <= 0) {
            removeFromCart(dishId)
            return
        }

        val updatedItems = items.map { item ->
            if (item.dishId == dishId) {
                item.copy(quantity = quantity.coerceAtMost(10))
            } else {
                item
            }
        }

        saveCart(updatedItems)
    }

    fun removeFromCart(dishId: String) {
        val updatedItems = getCartItems().filter {
            it.dishId != dishId
        }
        saveCart(updatedItems)
    }

    fun clearCart() {
        preferences.edit()
            .remove("cart_items")
            .apply()
    }

    fun getTotalQuantity(): Int {
        return getCartItems().sumOf { it.quantity }
    }
}
