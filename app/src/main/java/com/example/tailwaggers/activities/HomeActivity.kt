package com.example.tailwaggers.activities

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentTransaction
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tailwaggers.fragment.HomeFragment
import com.example.tailwaggers.R
import com.example.tailwaggers.adapter.AllProductAdapter
import com.example.tailwaggers.databinding.ActivityHomeBinding
import com.example.tailwaggers.model.Food
import com.example.tailwaggers.util.UtilObject
import com.example.tailwaggers.util.UtilObject.screenNavigation
import com.example.tailwaggers.util.UtilObject.setUpCustomToolBar
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class HomeActivity : AppCompatActivity() {

    var isFragmentVisible: Boolean = false
    private lateinit var allProductAdapter: AllProductAdapter
    var allProductList = mutableListOf<Food>()

    lateinit var homeFragment: HomeFragment
    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setUpCustomToolBar(this@HomeActivity)

        auth = Firebase.auth
        firestore = Firebase.firestore

        homeFragment = HomeFragment()

        loadFragment(homeFragment)

        initRecyclerView()
        searchFilter()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun loadFragment(fragment: Fragment) {
        val transaction: FragmentTransaction = supportFragmentManager.beginTransaction()
        transaction.replace(R.id.container_home, fragment)
        transaction.commit()
    }

    private fun initRecyclerView() {
        allProductAdapter = AllProductAdapter(this@HomeActivity, allProductList)
        binding.rvProductSearch.layoutManager = LinearLayoutManager(this)
        binding.rvProductSearch.adapter = allProductAdapter


        setVisibilityVisibleToFragmentHomeContainer()
        setVisibilityGoneToActivityRvProduct()
    }

    private fun searchFilter() {
       binding.ivProductSearchIcon.setOnClickListener {

           val searchQuery = binding.etSearchProduct.text.toString()

           searchProduct(searchQuery)
       }
   }
    private fun searchProduct(searchedText: String) {

        if (searchedText.isNotEmpty()) {

            allProductList.clear()

            firestore.collection("AllProducts")
                .whereGreaterThanOrEqualTo("foodName", searchedText)
                .get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {

                        for (document in task.result) {

                            val allProducts: Food = document.toObject(Food::class.java)
                            allProductList.add(allProducts)

                            setVisibilityVisibleToActivityRvProduct()
                            setVisibilityGoneToFragmentHomeContainer()

                            allProductAdapter.notifyDataSetChanged()
                        }
                    } else {
                        Toast.makeText(
                            this@HomeActivity,
                            "Product could not Found",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        }
    }
    private fun setVisibilityVisibleToFragmentHomeContainer() {
        binding.containerHome.visibility = View.VISIBLE
        isFragmentVisible = false
    }

    private fun setVisibilityGoneToActivityRvProduct() {
        binding.rvProductSearch.visibility = View.GONE
        isFragmentVisible = true
    }

    private fun setVisibilityGoneToFragmentHomeContainer() {
        binding.containerHome.visibility = View.GONE
        isFragmentVisible = true
    }

    private fun setVisibilityVisibleToActivityRvProduct() {
        binding.rvProductSearch.visibility = View.VISIBLE
        isFragmentVisible = false
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return super.onCreateOptionsMenu(menu)
    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        if (item.itemId == R.id.action_log_out){
            auth.signOut()
            Toast.makeText(this@HomeActivity,
                "Logged Out",Toast.LENGTH_SHORT).show()
            screenNavigation(this@HomeActivity, WelcomeActivity::class.java)
            finish()
        } else if (item.itemId == R.id.action_go_to_cart){
            screenNavigation(this, CartActivity::class.java)
        }
        return super.onOptionsItemSelected(item)
    }
}