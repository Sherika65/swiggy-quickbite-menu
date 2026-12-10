
package com.example.swiggyquickbitemenu.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Button
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import androidx.fragment.app.FragmentActivity
import com.example.swiggyquickbitemenu.R
import com.example.swiggyquickbitemenu.models.Dish
import com.example.swiggyquickbitemenu.state.FavoritesManager
import com.example.swiggyquickbitemenu.state.CartManager
import com.example.swiggyquickbitemenu.screens.DishDetailsFragment

class DishAdapter(
    private val dishes: List<Dish>,
    private val favoritesManager: FavoritesManager,
    private val cartManager: CartManager,
    private val restaurantId: String,
    private val restaurantName: String
) : RecyclerView.Adapter<DishAdapter.DishViewHolder>() {

    class DishViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val name: TextView = itemView.findViewById(R.id.tvDishName)
        val type: TextView = itemView.findViewById(R.id.tvDishType)
        val description: TextView = itemView.findViewById(R.id.tvDishDescription)
        val rating: TextView = itemView.findViewById(R.id.tvDishRating)
        val bestseller: TextView = itemView.findViewById(R.id.tvDishBestseller)
        val price: TextView = itemView.findViewById(R.id.tvDishPrice)
        val favoriteButton: Button = itemView.findViewById(R.id.btnFavorite)
        val addToCartButton: Button = itemView.findViewById(R.id.btnAddToCart)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DishViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dish, parent, false)

        return DishViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: DishViewHolder,
        position: Int
    ) {
        val dish = dishes[position]

        holder.name.text = dish.name
        holder.type.text = if (dish.isVeg) "🟢 Veg" else "🔴 Non-Veg"
        holder.description.text = dish.description

        if (dish.rating != null) {
            holder.rating.text = "⭐ ${dish.rating}"
            holder.rating.visibility = View.VISIBLE
        } else {
            holder.rating.visibility = View.GONE
        }

        holder.bestseller.visibility =
            if (dish.isBestseller) View.VISIBLE else View.GONE

        holder.price.text = "₹${dish.pricePaise / 100}"

        fun updateFavoriteButton() {
            holder.favoriteButton.text =
                if (favoritesManager.isFavorite(dish.id)) {
                    "❤️ Added to Favourites"
                } else {
                    "♡ Add to Favourites"
                }
        }

        updateFavoriteButton()

        holder.favoriteButton.setOnClickListener {
            if (favoritesManager.isFavorite(dish.id)) {
                favoritesManager.removeFavorite(dish.id)
            } else {
                favoritesManager.addFavorite(dish.id)
            }

            updateFavoriteButton()
        }

        holder.addToCartButton.setOnClickListener {
            val added = cartManager.addToCart(
                dish.id,
                restaurantId,
                restaurantName
            )

            if (added) {
                Toast.makeText(
                    holder.itemView.context,
                    "${dish.name} added to cart",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    holder.itemView.context,
                    "Clear your current cart before adding items from another restaurant.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        // Open Dish Details screen when the dish card is tapped
        holder.itemView.setOnClickListener {

            val detailsFragment = DishDetailsFragment.newInstance(
                dish.id,
                dish.name,
                dish.description,
                dish.pricePaise,
                dish.isVeg,
                dish.rating,
                dish.isBestseller,
                restaurantId,
                restaurantName
            )

            val activity = holder.itemView.context as? FragmentActivity

            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.main, detailsFragment)
                ?.addToBackStack(null)
                ?.commit()
        }
    }

    override fun getItemCount(): Int {
        return dishes.size
    }
}
