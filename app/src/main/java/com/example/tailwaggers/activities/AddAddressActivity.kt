package com.example.tailwaggers.activities

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tailwaggers.R
import com.example.tailwaggers.databinding.ActivityAddAddressBinding
import com.example.tailwaggers.util.UtilObject
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class AddAddressActivity : AppCompatActivity() {

    lateinit var firestore: FirebaseFirestore
    lateinit var firebaseAuth: FirebaseAuth
    lateinit var binding: ActivityAddAddressBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = Firebase.auth
        firestore = Firebase.firestore
        UtilObject.setUpCustomToolBar(this)

        navigationOfViews()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun navigationOfViews() {
        binding.btnConfirmAddress.setOnClickListener {

            if (validateAndGetTheAddressFromUsers().isNotEmpty()) {
                val hashMapAddress: MutableMap<String, String> = HashMap()
                val finalAddress = validateAndGetTheAddressFromUsers()

                hashMapAddress["address"] = finalAddress
                addAddressToFireStore(hashMapAddress)
            }
        }
    }


    private fun addAddressToFireStore(hashMapAddress: MutableMap<String, String>) {
        if (hashMapAddress.containsKey("address")) {
            firestore.collection("Users")
                .document(firebaseAuth.currentUser!!.uid)
                .collection("Address").add(hashMapAddress)
                .addOnCompleteListener { task ->

                    if (task.isSuccessful) {
                        Toast.makeText(
                            this,
                            "Address Added Successfully", Toast.LENGTH_SHORT
                        ).show()
                        finish()
                    }
                }
        }
    }

    private fun validateAndGetTheAddressFromUsers(): String {
        val name = binding.etAddName.text.toString()
        val address = binding.etAddFullAddress.text.toString()
        val city = binding.etAddCity.text.toString()
        val postalCode = binding.etAddPostalCode.text.toString()
        val phoneNumber = binding.etAddPhoneNumber.text.toString()

        var finalAddress = ""


        if (name.isEmpty()) {
            Toast.makeText(this, "Fill all the details", Toast.LENGTH_SHORT).show()
        } else if (address.isEmpty()) {
            Toast.makeText(this, "Fill all the details", Toast.LENGTH_SHORT).show()
        } else if (city.isEmpty()) {
            Toast.makeText(this, "Fill all the details", Toast.LENGTH_SHORT).show()
        } else if (postalCode.isEmpty()) {
            Toast.makeText(this, "Fill all the details", Toast.LENGTH_SHORT).show()
        } else if (phoneNumber.isEmpty()) {
            Toast.makeText(this, "Fill all the details", Toast.LENGTH_SHORT).show()
        } else {
            finalAddress = "$name, $address, $city, $postalCode, $phoneNumber"
        }
        return finalAddress
    }
}