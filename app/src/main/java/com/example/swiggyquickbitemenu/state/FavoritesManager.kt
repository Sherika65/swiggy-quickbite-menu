
package com.example.swiggyquickbitemenu.state

import android.content.Context

class FavoritesManager(context: Context) {

    private val preferences = context.getSharedPreferences(
        "quickbite.favourites.v1",
        Context.MODE_PRIVATE
    )

    fun getFavorites(): Set<String> {
        return preferences.getStringSet("favorite_dishes", emptySet())
            ?.toSet() ?: emptySet()
    }

    fun addFavorite(dishId: String) {
        val favorites = getFavorites().toMutableSet()
        favorites.add(dishId)

        preferences.edit()
            .putStringSet("favorite_dishes", favorites)
            .apply()
    }

    fun removeFavorite(dishId: String) {
        val favorites = getFavorites().toMutableSet()
        favorites.remove(dishId)

        preferences.edit()
            .putStringSet("favorite_dishes", favorites)
            .apply()
    }

    fun isFavorite(dishId: String): Boolean {
        return getFavorites().contains(dishId)
    }
}
