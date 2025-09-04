package com.example.tailwaggers.activities

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tailwaggers.R
import com.example.tailwaggers.adapter.CartItemAdapter
import com.example.tailwaggers.databinding.ActivityCartBinding
import com.example.tailwaggers.model.Food
import com.example.tailwaggers.util.UtilObject
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import java.io.Serializable

class CartActivity : AppCompatActivity() {

    private lateinit var firestore: FirebaseFirestore
    private lateinit var firebaseAuth: FirebaseAuth
    private var cartItemList = mutableListOf<Food>()
    private lateinit var cartItemAdapter: CartItemAdapter


    private lateinit var binding: ActivityCartBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firestore = Firebase.firestore
        firebaseAuth = Firebase.auth

        recyclerViewInit()
        getCartData()
        navigationOfViews()


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun navigationOfViews() {

        binding.btnOrderNow.setOnClickListener {
            UtilObject.screenNavigationWithDataPassingSerialize(this@CartActivity,
                SelectAddressActivity ::class.java,"fireStoreProductList",
                cartItemList as Serializable?
            )
        }

    }

    private fun getCartData() {
        val userId = firebaseAuth.currentUser!!.uid

        firestore.collection("Users")
            .document(userId)
            .collection("Cart")
            .get()
            .addOnCompleteListener { task->
                if (task.isSuccessful && task.result != null) {
                    cartItemList.clear()
                    for (document in task.result.documents) {
                        val cartItem = document.toObject(Food::class.java)
                        cartItem?.let {
                            it.documentId = document.id
                            cartItemList.add(it)
                        }
                    }

                    calculateTotalAmountOfAllProduct()
                    cartItemAdapter.notifyDataSetChanged()

                } else {

                    Toast.makeText(this, "Failed to load cart Data",
                        Toast.LENGTH_SHORT).show()
                }
            }
    }

    private fun recyclerViewInit() {
        binding.rvCart.layoutManager = LinearLayoutManager(this)
        binding.rvCart.setHasFixedSize(true)

        cartItemAdapter = CartItemAdapter(
            this,
            cartItemList,
            firebaseAuth,
            firestore,
            CartItemRemovedImpl(this)
        )
        binding.rvCart.adapter = cartItemAdapter
    }

    private fun calculateTotalAmountOfAllProduct() {

        var totalAmount = 0.0
        for (cartItem in cartItemList) {
            cartItem.foodQuantity?.let { quantity ->
                cartItem.foodPrice?.let { price ->
                    totalAmount += quantity.toDouble() * price
                }
            }

        }

        binding.tvTotalValue.text = "Overall Total Amount: ₹$totalAmount"
    }
    class CartItemRemovedImpl(private val cartActivity: CartActivity) :
        CartItemAdapter.CartItemViewHolder.ItemRemoved {
        override fun onItemRemoved(itemList: List<Food>) {
            cartActivity.calculateTotalAmountOfAllProduct()
        }
    }
}



