
package com.example.swiggyquickbitemenu.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.swiggyquickbitemenu.R
import com.example.swiggyquickbitemenu.adapters.DishAdapter
import com.example.swiggyquickbitemenu.data.MenuRepository
import com.example.swiggyquickbitemenu.state.FavoritesManager
import com.example.swiggyquickbitemenu.state.CartManager

class RestaurantMenuFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(
            R.layout.fragment_restaurant_menu,
            container,
            false
        )

        val restaurantId =
            arguments?.getString("restaurant_id") ?: ""

        val restaurantName =
            arguments?.getString("restaurant_name") ?: "Restaurant Menu"

        val title = view.findViewById<TextView>(R.id.tvMenuTitle)
        val subtitle = view.findViewById<TextView>(R.id.tvMenuSubtitle)
        val recyclerView =
            view.findViewById<RecyclerView>(R.id.recyclerDishes)

        title.text = restaurantName
        subtitle.text = "Choose your favourite dishes"

        recyclerView.layoutManager =
            LinearLayoutManager(requireContext())

        val repository = MenuRepository(requireContext())
        val dishes = repository.loadDishes(restaurantId)

        val favoritesManager = FavoritesManager(requireContext())
        val cartManager = CartManager(requireContext())

        recyclerView.adapter = DishAdapter(
            dishes,
            favoritesManager,
            cartManager,
            restaurantId,
            restaurantName
        )

        return view
    }

    companion object {
        fun newInstance(
            restaurantId: String,
            restaurantName: String
        ): RestaurantMenuFragment {

            val fragment = RestaurantMenuFragment()

            val args = Bundle()
            args.putString("restaurant_id", restaurantId)
            args.putString("restaurant_name", restaurantName)

            fragment.arguments = args

            return fragment
        }
    }
}
