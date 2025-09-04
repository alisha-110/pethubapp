package com.example.tailwaggers.activities

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tailwaggers.R
import com.example.tailwaggers.databinding.ActivityPaymentBinding
import com.example.tailwaggers.model.Food
import com.example.tailwaggers.model.SelectedAddress
import com.example.tailwaggers.util.UtilObject

class PaymentActivity : AppCompatActivity() {

    private lateinit var allProductList: List<Food>

    lateinit var binding: ActivityPaymentBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityPaymentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        UtilObject.setUpCustomToolBar(this)

        getDataFromSelectedAddress()
        calculateTotalAmountOfProductsFromSelectedAddressActivity()
        navigationOfViews()



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun navigationOfViews() {
        binding.btnCheckOut.setOnClickListener {

            UtilObject.screenNavigation(
                this@PaymentActivity,
                PaymentFinishActivity::class.java
            )

            Toast.makeText(this@PaymentActivity, "Transaction Successful",
                Toast.LENGTH_SHORT).show()
        }
    }

    private fun calculateTotalAmountOfProductsFromSelectedAddressActivity() {
        allProductList = intent.getSerializableExtra("fireStoreProductList") as List<Food>
        var totalAmount = 0.0

        for (fireStoreProduct in allProductList) {
            val productQty:Int = fireStoreProduct.foodQuantity!!
            val productPrice:Double = fireStoreProduct.foodPrice!!.toDouble()

            totalAmount += productQty * productPrice
        }
        val totalAmountWithRupeeSign = getString(R.string.rupee_sign, totalAmount.toString())
        binding.tvPaymentTotalValue.text = totalAmountWithRupeeSign
    }

    private fun getDataFromSelectedAddress() {
        val selectAddress = intent.getParcelableExtra<SelectedAddress>("selectedAddress")

        if (selectAddress != null) {
            binding.tvDeliveryAddress.text = selectAddress.address
        }

    }
}