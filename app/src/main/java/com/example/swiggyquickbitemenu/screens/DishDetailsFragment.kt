
package com.example.swiggyquickbitemenu.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.swiggyquickbitemenu.R
import com.example.swiggyquickbitemenu.state.CartManager

class DishDetailsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(
            R.layout.fragment_dish_details,
            container,
            false
        )

        val dishId = arguments?.getString("dish_id") ?: ""
        val dishName = arguments?.getString("dish_name") ?: ""
        val description = arguments?.getString("description") ?: ""
        val pricePaise = arguments?.getInt("price_paise") ?: 0
        val isVeg = arguments?.getBoolean("is_veg") ?: false
        val rating = arguments?.getDouble("rating", -1.0) ?: -1.0
        val isBestseller = arguments?.getBoolean("is_bestseller") ?: false
        val restaurantId = arguments?.getString("restaurant_id") ?: ""
        val restaurantName = arguments?.getString("restaurant_name") ?: ""

        view.findViewById<TextView>(R.id.tvDetailName).text = dishName

        view.findViewById<TextView>(R.id.tvDetailType).text =
            if (isVeg) "🟢 Veg" else "🔴 Non-Veg"

        view.findViewById<TextView>(R.id.tvDetailRating).apply {
            if (rating >= 0) {
                text = "⭐ $rating"
                visibility = View.VISIBLE
            } else {
                visibility = View.GONE
            }
        }

        view.findViewById<TextView>(R.id.tvDetailPrice).text =
            "₹${pricePaise / 100}"

        view.findViewById<TextView>(R.id.tvDetailDescription).text =
            description

        view.findViewById<TextView>(R.id.tvDetailBestseller).apply {
            visibility = if (isBestseller) View.VISIBLE else View.GONE
        }

        val addButton =
            view.findViewById<Button>(R.id.btnDetailAddToCart)

        addButton.setOnClickListener {

            val cartManager = CartManager(requireContext())

            val added = cartManager.addToCart(
                dishId,
                restaurantId,
                restaurantName
            )

            if (added) {
                Toast.makeText(
                    requireContext(),
                    "$dishName added to cart",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    requireContext(),
                    "Clear your current cart before adding items from another restaurant.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        return view
    }

    companion object {

        fun newInstance(
            dishId: String,
            dishName: String,
            description: String,
            pricePaise: Int,
            isVeg: Boolean,
            rating: Double?,
            isBestseller: Boolean,
            restaurantId: String,
            restaurantName: String
        ): DishDetailsFragment {

            val fragment = DishDetailsFragment()
            val args = Bundle()

            args.putString("dish_id", dishId)
            args.putString("dish_name", dishName)
            args.putString("description", description)
            args.putInt("price_paise", pricePaise)
            args.putBoolean("is_veg", isVeg)
            args.putDouble("rating", rating ?: -1.0)
            args.putBoolean("is_bestseller", isBestseller)
            args.putString("restaurant_id", restaurantId)
            args.putString("restaurant_name", restaurantName)

            fragment.arguments = args

            return fragment
        }
    }
}
