
package com.example.swiggyquickbitemenu.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.swiggyquickbitemenu.R
import com.example.swiggyquickbitemenu.models.Restaurant

class RestaurantAdapter(
    private val restaurants: List<Restaurant>,
    private val onRestaurantClick: (Restaurant) -> Unit
) : RecyclerView.Adapter<RestaurantAdapter.RestaurantViewHolder>() {

    class RestaurantViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val name: TextView = itemView.findViewById(R.id.tvRestaurantName)
        val cuisines: TextView = itemView.findViewById(R.id.tvCuisines)
        val info: TextView = itemView.findViewById(R.id.tvRestaurantInfo)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RestaurantViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_restaurant, parent, false)

        return RestaurantViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: RestaurantViewHolder,
        position: Int
    ) {
        val restaurant = restaurants[position]

        holder.name.text = restaurant.name
        holder.cuisines.text = restaurant.cuisines.joinToString(", ")
        holder.info.text =
            "${restaurant.rating} ★  •  ${restaurant.deliveryTimeMins} mins  •  ₹${restaurant.costForTwo} for two"

        holder.itemView.setOnClickListener {
            onRestaurantClick(restaurant)
        }

    }

    override fun getItemCount(): Int {
        return restaurants.size
    }


}
