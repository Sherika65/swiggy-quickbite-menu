
package com.example.swiggyquickbitemenu.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.swiggyquickbitemenu.R
import com.example.swiggyquickbitemenu.adapters.FavoritesAdapter
import com.example.swiggyquickbitemenu.data.MenuRepository
import com.example.swiggyquickbitemenu.state.FavoritesManager

class FavoritesFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(
            R.layout.fragment_favorites,
            container,
            false
        )

        val recyclerView = view.findViewById<RecyclerView>(
            R.id.recyclerFavorites
        )

        val emptyMessage = view.findViewById<TextView>(
            R.id.tvEmptyFavorites
        )

        recyclerView.layoutManager =
            LinearLayoutManager(requireContext())

        val favoritesManager = FavoritesManager(requireContext())
        val repository = MenuRepository(requireContext())

        val allRestaurants = repository.loadRestaurants()

        val allDishes = allRestaurants.flatMap { restaurant ->
            repository.loadDishes(restaurant.id)
        }

        val favoriteDishes = allDishes.filter { dish ->
            favoritesManager.isFavorite(dish.id)
        }

        if (favoriteDishes.isEmpty()) {
            emptyMessage.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            emptyMessage.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE

            recyclerView.adapter = FavoritesAdapter(favoriteDishes) { dish ->
                favoritesManager.removeFavorite(dish.id)

                Toast.makeText(
                    requireContext(),
                    "${dish.name} removed from favourites",
                    Toast.LENGTH_SHORT
                ).show()

                parentFragmentManager.beginTransaction()
                    .replace(R.id.main, FavoritesFragment())
                    .commit()
            }
        }

        return view
    }
}
