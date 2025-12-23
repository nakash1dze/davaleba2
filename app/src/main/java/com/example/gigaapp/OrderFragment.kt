package com.example.gigaapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.navigation.fragment.findNavController

class OrderFragment : Fragment() {

    private var quantity = 1
    private val pricePerItem = 4.53
    private val deliveryFee = 1.0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_order, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val backButton = view.findViewById<ImageView>(R.id.back_button)
        backButton.setOnClickListener {
            findNavController().popBackStack()
        }

        val plusButton = view.findViewById<ImageButton>(R.id.plus_button)
        val minusButton = view.findViewById<ImageButton>(R.id.minus_button)
        val quantityText = view.findViewById<TextView>(R.id.quantity_text)
        val priceValue = view.findViewById<TextView>(R.id.price_value)
        val walletAmount = view.findViewById<TextView>(R.id.wallet_amount)

        plusButton.setOnClickListener {
            quantity++
            updatePrice(quantityText, priceValue, walletAmount)
        }

        minusButton.setOnClickListener {
            if (quantity > 1) {
                quantity--
                updatePrice(quantityText, priceValue, walletAmount)
            }
        }

        val orderButton = view.findViewById<Button>(R.id.order_button)
        orderButton.setOnClickListener {
            findNavController().navigate(R.id.mainfragment)
        }

        updatePrice(quantityText, priceValue, walletAmount)
    }

    private fun updatePrice(quantityText: TextView, priceValue: TextView, walletAmount: TextView) {
        quantityText.text = quantity.toString()
        val totalPrice = pricePerItem * quantity
        priceValue.text = "$ ${String.format("%.2f", totalPrice)}"
        walletAmount.text = "$ ${String.format("%.2f", totalPrice + deliveryFee)}"
    }

    companion object {
        @JvmStatic
        fun newInstance() = OrderFragment()
    }
}