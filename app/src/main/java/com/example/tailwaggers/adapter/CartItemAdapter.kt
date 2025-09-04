package com.example.tailwaggers.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.tailwaggers.R
import com.example.tailwaggers.databinding.RvCartItemRowBinding
import com.example.tailwaggers.model.Food
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class CartItemAdapter (
    val context: Context,
    private val cartItemList: MutableList<Food>,
    private val firebaseAuth: FirebaseAuth,
    private val firestore: FirebaseFirestore,
    private val itemRemoved: CartItemViewHolder.ItemRemoved
    ) : RecyclerView.Adapter<CartItemAdapter.CartItemViewHolder>() {

    class CartItemViewHolder(val binding: RvCartItemRowBinding) :
        RecyclerView.ViewHolder(binding.root) {

        interface ItemRemoved {

            fun onItemRemoved(itemList: List<Food>)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartItemViewHolder {

        val binding = RvCartItemRowBinding
            .inflate(LayoutInflater.from(parent.context), parent, false)
        return CartItemViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return cartItemList.size
    }

    override fun onBindViewHolder(holder: CartItemViewHolder, position: Int) {

        val cartItem = cartItemList[position]
        val drawableResId = context.resources.getIdentifier(
            cartItem.foodDrawableName,
            "drawable", context.packageName
        )
        holder.binding.ivCartItemProduct.setImageResource(drawableResId)

        holder.binding.tvCartProductQty.text = "Qty: ${cartItem.foodQuantity}"

        holder.binding.tvCartProductName.text = cartItem.foodName

        val priceWithSymbol = holder.itemView.context.getString(
            R.string.rupee_sign,
            cartItem.foodPrice.toString())

        holder.binding.tvCartProductPrice.text = priceWithSymbol

        val totalAmountOfProduct = cartItem.foodQuantity?.let { quantity ->
            cartItem.foodPrice?.let { price ->
                quantity.toDouble() * price
            }
        } ?: 0.0
        holder.binding.tvCartProductTotal.text = "Total: $totalAmountOfProduct"
        holder.binding.tvCartProductItemRemove.setOnClickListener {
            val userId = firebaseAuth.currentUser!!.uid
            val productId = cartItem.documentId
            firestore.collection("Users")
                .document(userId)
                .collection("Cart")
                .document(productId!!)
                .delete()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        cartItemList.removeAt(holder.adapterPosition)
                        notifyItemRemoved(holder.adapterPosition)
                        itemRemoved.onItemRemoved(cartItemList)

                        Toast.makeText(
                            context, "Product Removed",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(
                            context, "Failed to remove the product!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        }
    }
}