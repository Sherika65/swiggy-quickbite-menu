
package com.example.swiggyquickbitemenu.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.swiggyquickbitemenu.R
import com.example.swiggyquickbitemenu.models.Dish
import com.example.swiggyquickbitemenu.state.CartItem

class CartAdapter(
    private val items: List<CartItem>,
    private val dishes: Map<String, Dish>,
    private val onIncrease: (CartItem) -> Unit,
    private val onDecrease: (CartItem) -> Unit,
    private val onRemove: (CartItem) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val name: TextView = itemView.findViewById(R.id.tvCartDishName)
        val price: TextView = itemView.findViewById(R.id.tvCartDishPrice)
        val quantity: TextView = itemView.findViewById(R.id.tvCartQuantity)
        val increase: Button = itemView.findViewById(R.id.btnIncrease)
        val decrease: Button = itemView.findViewById(R.id.btnDecrease)
        val remove: Button = itemView.findViewById(R.id.btnRemove)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: CartViewHolder,
        position: Int
    ) {
        val item = items[position]
        val dish = dishes[item.dishId] ?: return

        holder.name.text = dish.name
        holder.price.text = "₹${dish.pricePaise / 100}"
        holder.quantity.text = item.quantity.toString()

        holder.increase.isEnabled = item.quantity < 10
        holder.decrease.isEnabled = true

        holder.increase.setOnClickListener {
            onIncrease(item)
        }

        holder.decrease.setOnClickListener {
            onDecrease(item)
        }

        holder.remove.setOnClickListener {
            onRemove(item)
        }
    }

    override fun getItemCount(): Int = items.size
}
