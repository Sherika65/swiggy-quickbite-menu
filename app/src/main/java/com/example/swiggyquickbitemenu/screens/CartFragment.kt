
package com.example.swiggyquickbitemenu.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.swiggyquickbitemenu.R
import com.example.swiggyquickbitemenu.adapters.CartAdapter
import com.example.swiggyquickbitemenu.data.MenuRepository
import com.example.swiggyquickbitemenu.state.CartManager

class CartFragment : Fragment() {

    private lateinit var cartManager: CartManager
    private lateinit var recyclerView: RecyclerView
    private lateinit var emptyMessage: TextView
    private lateinit var restaurantName: TextView
    private lateinit var subtotalText: TextView
    private lateinit var deliveryText: TextView
    private lateinit var taxText: TextView
    private lateinit var totalText: TextView
    private lateinit var placeOrderButton: Button

    private val deliveryFeePaise = 3000

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(
            R.layout.fragment_cart,
            container,
            false
        )

        cartManager = CartManager(requireContext())

        recyclerView = view.findViewById(R.id.recyclerCart)
        emptyMessage = view.findViewById(R.id.tvEmptyCart)
        restaurantName = view.findViewById(R.id.tvCartRestaurant)
        subtotalText = view.findViewById(R.id.tvSubtotal)
        deliveryText = view.findViewById(R.id.tvDeliveryFee)
        taxText = view.findViewById(R.id.tvTax)
        totalText = view.findViewById(R.id.tvGrandTotal)
        placeOrderButton = view.findViewById(R.id.btnPlaceOrder)

        recyclerView.layoutManager =
            LinearLayoutManager(requireContext())

        placeOrderButton.setOnClickListener {
            Toast.makeText(
                requireContext(),
                "Checkout demo only. No real order or payment is placed.",
                Toast.LENGTH_LONG
            ).show()
        }

        refreshCart()

        return view
    }

    private fun refreshCart() {

        val cartItems = cartManager.getCartItems()

        val repository = MenuRepository(requireContext())

        val allRestaurants = repository.loadRestaurants()

        val allDishes = allRestaurants.flatMap { restaurant ->
            repository.loadDishes(restaurant.id)
        }

        val dishMap = allDishes.associateBy { it.id }

        val validItems = cartItems.filter { dishMap.containsKey(it.dishId) }

        val subtotalPaise = validItems.sumOf { item ->
            (dishMap[item.dishId]?.pricePaise ?: 0) * item.quantity
        }

        val deliveryPaise =
            if (validItems.isEmpty()) 0 else deliveryFeePaise

        val taxPaise = subtotalPaise * 5 / 100

        val grandTotalPaise =
            subtotalPaise + deliveryPaise + taxPaise

        fun formatPrice(paise: Int): String {
            return "₹${paise / 100}.${(paise % 100).toString().padStart(2, '0')}"
        }

        if (validItems.isEmpty()) {
            emptyMessage.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
            restaurantName.visibility = View.GONE
            placeOrderButton.isEnabled = false
        } else {
            emptyMessage.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
            restaurantName.visibility = View.VISIBLE
            placeOrderButton.isEnabled = true

            restaurantName.text =
                "Restaurant: ${validItems.first().restaurantName}"

            recyclerView.adapter = CartAdapter(
                validItems,
                dishMap,
                onIncrease = { item ->
                    cartManager.updateQuantity(
                        item.dishId,
                        item.quantity + 1
                    )
                    refreshCart()
                },
                onDecrease = { item ->
                    cartManager.updateQuantity(
                        item.dishId,
                        item.quantity - 1
                    )
                    refreshCart()
                },
                onRemove = { item ->
                    cartManager.removeFromCart(item.dishId)
                    refreshCart()
                }
            )
        }

        subtotalText.text =
            "Item Total: ${formatPrice(subtotalPaise)}"

        deliveryText.text =
            "Delivery Fee: ${formatPrice(deliveryPaise)}"

        taxText.text =
            "Taxes (5%): ${formatPrice(taxPaise)}"

        totalText.text =
            "Grand Total: ${formatPrice(grandTotalPaise)}"
    }

    override fun onResume() {
        super.onResume()

        if (::cartManager.isInitialized &&
            ::recyclerView.isInitialized
        ) {
            refreshCart()
        }
    }
}
