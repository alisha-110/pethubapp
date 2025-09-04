package com.example.tailwaggers.activities

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tailwaggers.R
import com.example.tailwaggers.adapter.SelectAddressAdapter
import com.example.tailwaggers.databinding.ActivitySelectAddressBinding
import com.example.tailwaggers.model.Food
import com.example.tailwaggers.model.SelectedAddress
import com.example.tailwaggers.util.UtilObject
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import java.io.Serializable

class SelectAddressActivity : AppCompatActivity() {

    private var firebaseAuth: FirebaseAuth? = null
    private var firestore: FirebaseFirestore? = null
    private var selectAddressAdapter: SelectAddressAdapter? = null
    private var addressList: MutableList<SelectedAddress>? = null

    var fireStoreProductList: MutableList<Food>? = null

    lateinit var binding: ActivitySelectAddressBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySelectAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = Firebase.auth
        firestore = Firebase.firestore

        getProductListFromCartActivity()
        initRecyclerView()
        navigationOfViews()
        getAddressFromFireStore()


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun getProductListFromCartActivity() {
        fireStoreProductList = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("fireStoreProductList", ArrayList::class.java)
                ?.let { it->

                (it as? ArrayList<*>)?.filterIsInstance<Food>()?.let {
                    ArrayList(it)

                }
            }
        } else {
            intent.getSerializableExtra("fireStoreProductList")?.let { it->
                (it  as? ArrayList<*>)?.filterIsInstance<Food>()?.let{
                    ArrayList(it)
                }
            }
        }
    }

    private fun getAddressFromFireStore() {
        firestore?.collection("Users")
            ?.document(firebaseAuth?.currentUser!!.uid)
            ?.collection("Address")?.get()!!.addOnCompleteListener { task ->

                if (task.isSuccessful) {
                    val newAddressList = mutableListOf<SelectedAddress>()
                    for (documentSnapshot in task.result) {
                        val showAddress = documentSnapshot.toObject(SelectedAddress::class.java)
                        newAddressList.add(showAddress)
                    }
                    if (newAddressList.isNotEmpty()) {
                        newAddressList.last().isSelected = true
                    }
                    addressList?.clear()
                    addressList?.addAll(newAddressList)
                    selectAddressAdapter?.notifyDataSetChanged()
                }
            }
    }

    private fun navigationOfViews() {
        binding.btnAddAddress.setOnClickListener {
            UtilObject.screenNavigation(
                this@SelectAddressActivity,
                AddAddressActivity::class.java)
            finish()
        }

        binding.btnContinuePayment.setOnClickListener {


            if(fireStoreProductList != null && fireStoreProductList!!.isNotEmpty()) {
                val selectedAddress = selectAddressAdapter?.getSelectedAddress()

                if (selectedAddress != null){
                    val intent = Intent(this, PaymentActivity::class.java)
                    intent.putExtra("selectedAddress", selectedAddress)
                    intent.putExtra("fireStoreProductList", fireStoreProductList as Serializable)
                    startActivity(intent)

                } else {
                    Toast.makeText(this,"Please Select An Address",
                        Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun initRecyclerView() {
        addressList = ArrayList()
        binding.rvAddress.layoutManager = LinearLayoutManager(this)
        selectAddressAdapter = SelectAddressAdapter(this@SelectAddressActivity,
            addressList as ArrayList<SelectedAddress>)
        binding.rvAddress.adapter = selectAddressAdapter
    }
}