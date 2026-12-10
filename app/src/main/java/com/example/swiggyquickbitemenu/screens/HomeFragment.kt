
package com.example.swiggyquickbitemenu.screens

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.CheckBox
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.swiggyquickbitemenu.R
import com.example.swiggyquickbitemenu.adapters.RestaurantAdapter
import com.example.swiggyquickbitemenu.data.MenuRepository

class HomeFragment : Fragment() {

    private val searchHandler = Handler(Looper.getMainLooper())
    private var searchRunnable: Runnable? = null

    override fun onDestroyView() {
        searchRunnable?.let { searchHandler.removeCallbacks(it) }
        super.onDestroyView()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_home, container, false)

        val recyclerView =
            view.findViewById<RecyclerView>(R.id.recyclerRestaurants)

        val searchBox = view.findViewById<EditText>(R.id.etSearch)
        val foodFilter = view.findViewById<RadioGroup>(R.id.rgFoodFilter)
        val ratingFilter = view.findViewById<CheckBox>(R.id.cbRating)

        val favoritesButton =
            view.findViewById<Button>(R.id.btnFavorites)

        val cartButton =
            view.findViewById<Button>(R.id.btnCart)

        favoritesButton.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.main, FavoritesFragment())
                .addToBackStack(null)
                .commit()
        }

        cartButton.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.main, CartFragment())
                .addToBackStack(null)
                .commit()
        }

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val repository = MenuRepository(requireContext())
        val restaurants = repository.loadRestaurants()

        fun showRestaurants() {

            val searchText = searchBox.text.toString()
            val selectedFilter = foodFilter.checkedRadioButtonId

            val filteredRestaurants = restaurants.filter { restaurant ->

                val matchesSearch =
                    restaurant.name.contains(searchText, true) ||
                            restaurant.cuisines.any {
                                it.contains(searchText, true)
                            }

                val matchesFood = when (selectedFilter) {
                    R.id.rbVeg -> restaurant.isPureVeg
                    R.id.rbNonVeg -> !restaurant.isPureVeg
                    else -> true
                }

                val matchesRating =
                    !ratingFilter.isChecked || restaurant.rating >= 4.0

                matchesSearch && matchesFood && matchesRating
            }

            recyclerView.adapter =
                RestaurantAdapter(filteredRestaurants) { restaurant ->

                    val menuFragment =
                        RestaurantMenuFragment.newInstance(
                            restaurant.id,
                            restaurant.name
                        )

                    parentFragmentManager.beginTransaction()
                        .replace(R.id.main, menuFragment)
                        .addToBackStack(null)
                        .commit()
                }
        }

        showRestaurants()

        searchBox.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {
                searchRunnable?.let {
                    searchHandler.removeCallbacks(it)
                }

                searchRunnable = Runnable {
                    showRestaurants()
                }

                searchHandler.postDelayed(searchRunnable!!, 300)
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        foodFilter.setOnCheckedChangeListener { _, _ ->
            showRestaurants()
        }

        ratingFilter.setOnCheckedChangeListener { _, _ ->
            showRestaurants()
        }

        return view
    }
}
