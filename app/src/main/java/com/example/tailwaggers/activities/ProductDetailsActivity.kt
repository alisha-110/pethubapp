package com.example.tailwaggers.activities

import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tailwaggers.R
import com.example.tailwaggers.databinding.ActivityProductDetailsBinding
import com.example.tailwaggers.model.Food
import com.example.tailwaggers.util.UtilObject
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class ProductDetailsActivity : AppCompatActivity() {

    var product: Food? = null

    lateinit var firestore: FirebaseFirestore
    lateinit var firebaseAuth: FirebaseAuth

    lateinit var binding: ActivityProductDetailsBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityProductDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        UtilObject.setUpCustomToolBar(this)

        firebaseAuth = Firebase.auth
        firestore = Firebase.firestore

        getDataFromIntent()
        getProductQty()


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun getDataFromIntent() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            product = intent.getParcelableExtra("productDetails", Food::class.java)
        } else {

            product = intent.getParcelableExtra("productDetails")
        }

        product?.let {
            getProductData(it)
            checkRatingAndSetDescription(it)
            navigationOfViews(it)

        }

    }

    private fun checkRatingAndSetDescription(product: Food) {

        val productRating = product.foodRating.toString()

        val ratingDescription = when {

            productRating!! >= 4.5.toString() -> "Excellent"
            productRating >= 4.0.toString() -> "Good"
            else -> { "Average" }
        }
        binding.tvProductDescription.text = ratingDescription

    }


    private fun getProductData(product: Food) {
        val drawableResId = resources.getIdentifier(
            product.foodDrawableName,
            "drawable", packageName)
        if(drawableResId != 0){
            binding.ivProductItem.setImageResource(drawableResId)
        }

        val priceWithSymbol = getString(R.string.rupee_sign, product.foodPrice.toString())

        binding.tvProductPrice.text = priceWithSymbol

        binding.tvProductDescription.text = product.foodDescription
        binding.tvProductName.text = product.foodName
        binding.btnProductRating.text = product.foodRating.toString()

    }

    private fun getProductQty() {

        binding.btnIncreaseProductQty.setOnClickListener {
            val currentValue = binding.btnProductQty.text.toString()
            var qtyValue = currentValue.toInt()
            qtyValue++

            binding.btnProductQty.text = String.format(qtyValue.toString())

        }

        binding.btnDecreaseProductQty.setOnClickListener {

            val currentValue = binding.btnProductQty.text.toString()
            var qtyValue = currentValue.toInt()
            if (qtyValue > 1) {
                qtyValue--
                binding.btnProductQty.text = String.format(qtyValue.toString())
            }
        }
    }

    private fun navigationOfViews(product: Food) {

        binding.btnAddToCart.setOnClickListener {

            val productQty = binding.btnProductQty.text.toString().toInt()
            val cartItem = Food(
                foodName = product.foodName,
                foodDescription = product.foodDescription,
                foodDrawableName = product.foodDrawableName,
                foodRating = product.foodRating,
                categoryType = product.categoryType,
                foodPrice = product.foodPrice,
                foodQuantity = productQty
            )
            UtilObject.screenNavigation(this@ProductDetailsActivity, CartActivity::class.java)
            addToCart(cartItem)
        }
    }

    private fun addToCart(cartItem: Food) {

        val userId = firebaseAuth.currentUser?.uid

        if (userId != null) {

            firestore.collection("Users")
                .document(userId)
                .collection("Cart")
                .add(cartItem)
                .addOnSuccessListener {
                    Toast.makeText(
                        this@ProductDetailsActivity,
                        "Item Added To Cart",
                        Toast.LENGTH_SHORT
                    ).show()
                }.addOnFailureListener {
                    Toast.makeText(
                        this@ProductDetailsActivity,
                        "Failure To Add Item",
                        Toast.LENGTH_SHORT
                    ).show()
                }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.cart_menu,menu)
        return super.onCreateOptionsMenu(menu)
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if(item.itemId == R.id.cart){
            UtilObject.screenNavigation(this@ProductDetailsActivity,
                CartActivity::class.java)
        }
        return super.onOptionsItemSelected(item)
    }

}
