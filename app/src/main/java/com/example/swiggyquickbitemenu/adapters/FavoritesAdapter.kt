
package com.example.swiggyquickbitemenu.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.swiggyquickbitemenu.R
import com.example.swiggyquickbitemenu.models.Dish

class FavoritesAdapter(
    private val dishes: List<Dish>,
    private val onRemoveClick: (Dish) -> Unit
) : RecyclerView.Adapter<FavoritesAdapter.FavoriteViewHolder>() {

    class FavoriteViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val name: TextView = itemView.findViewById(R.id.tvDishName)
        val type: TextView = itemView.findViewById(R.id.tvDishType)
        val description: TextView =
            itemView.findViewById(R.id.tvDishDescription)
        val rating: TextView = itemView.findViewById(R.id.tvDishRating)
        val bestseller: TextView =
            itemView.findViewById(R.id.tvDishBestseller)
        val price: TextView = itemView.findViewById(R.id.tvDishPrice)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FavoriteViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dish, parent, false)

        return FavoriteViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: FavoriteViewHolder,
        position: Int
    ) {
        val dish = dishes[position]

        holder.name.text = dish.name
        holder.type.text = if (dish.isVeg) "🟢 Veg" else "🔴 Non-Veg"
        holder.description.text = dish.description
        holder.price.text = "₹${dish.pricePaise / 100}"

        holder.rating.text = if (dish.rating != null) {
            "⭐ ${dish.rating}"
        } else {
            ""
        }

        holder.bestseller.visibility =
            if (dish.isBestseller) View.VISIBLE else View.GONE

        holder.itemView.setOnLongClickListener {
            onRemoveClick(dish)
            true
        }
    }

    override fun getItemCount(): Int {
        return dishes.size
    }
}
