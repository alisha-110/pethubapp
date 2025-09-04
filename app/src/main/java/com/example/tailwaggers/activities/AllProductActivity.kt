package com.example.tailwaggers.activities

import android.os.Bundle
import android.view.Menu
import android.widget.SearchView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.example.tailwaggers.R
import com.example.tailwaggers.adapter.AllProductAdapter
import com.example.tailwaggers.databinding.ActivityAllProductBinding
import com.example.tailwaggers.model.Food
import com.example.tailwaggers.util.UtilObject
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class AllProductActivity : AppCompatActivity() {
    private lateinit var allProductAdapter: AllProductAdapter
    var allProductsList = mutableListOf<Food>()
    private lateinit var firestore: FirebaseFirestore

    lateinit var binding: ActivityAllProductBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityAllProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val categoryType = intent.getStringExtra("categoryType")

        firestore = Firebase.firestore

        UtilObject.setUpCustomToolBar(this@AllProductActivity)

        initRecyclerView()
        getDataFromAllProducts(categoryType)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.search_menu, menu)
        val menuItem = menu.findItem(R.id.action_search)
        val searchView = menuItem.actionView as SearchView

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {

                searchProduct(query)
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                return false
            }
        })
        return super.onCreateOptionsMenu(menu)
    }
    private fun searchProduct(query: String?) {

        if (query != null) {
            val uniqueProducts = mutableSetOf<Food>()
            firestore.collection("AllProducts")
                .whereGreaterThanOrEqualTo("foodName", query)
                .get()
                .addOnCompleteListener {
                    if (it.isSuccessful) {
                        for (document in it.result) {
                            var allProducts: Food = document.toObject(Food::class.java)
                            allProductsList.clear()
                            uniqueProducts.add(allProducts)
                            allProductsList.addAll(uniqueProducts)
                            allProductAdapter.notifyDataSetChanged()
                        }
                    } else {
                        Toast.makeText(
                            this,
                            "Error Something Wrong!", Toast.LENGTH_SHORT
                        ).show()
                    }
                }


        }

    }

    private fun getDataFromAllProducts(categoryType: String?) {
        if (categoryType.isNullOrEmpty()) {

            firestore.collection("AllProducts")
                .get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        for (document in task.result) {
                            val allProducts: Food = document.toObject(Food::class.java)
                            allProductsList.add(allProducts)
                            allProductAdapter.notifyItemInserted(document.data.size)
                        }
                    } else {
                        Toast.makeText(
                            this@AllProductActivity,
                            "Error Something Wrong!", Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        } else if (categoryType == "Cat") {

            firestore.collection("AllProducts")
                .whereEqualTo("categoryType", "Cat")
                .get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        for (document in task.result) {
                            val allProducts = document.toObject(Food::class.java)
                            allProductsList.add(allProducts)
                            allProductAdapter.notifyItemInserted(document.data.size)
                        }
                    } else {
                        Toast.makeText(
                            this@AllProductActivity,
                            "Error Something Wrong!", Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        } else if (categoryType == "Dog") {

            firestore.collection("AllProducts")
                .whereEqualTo("categoryType", "Dog")
                .get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        for (document in task.result) {
                            val allProducts = document.toObject(Food::class.java)
                            allProductsList.add(allProducts)
                            allProductAdapter.notifyItemInserted(document.data.size)
                        }
                    } else {
                        Toast.makeText(
                            this@AllProductActivity,
                            "Error Something Wrong!", Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        } else if (categoryType == "Fish") {
            firestore.collection("AllProducts")
                .whereEqualTo("categoryType", "Fish")
                .get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        for (document in task.result) {
                            val allProducts = document.toObject(Food::class.java)
                            allProductsList.add(allProducts)
                            allProductAdapter.notifyItemInserted(document.data.size)
                        }
                    } else {
                        Toast.makeText(
                            this@AllProductActivity,
                            "Error Something Wrong!", Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        }
    }


    private fun initRecyclerView() {

        allProductAdapter = AllProductAdapter(this@AllProductActivity, allProductsList)
        binding.rvAllProducts.layoutManager = GridLayoutManager(this@AllProductActivity,
            2)
        binding.rvAllProducts.adapter = allProductAdapter
    }
}