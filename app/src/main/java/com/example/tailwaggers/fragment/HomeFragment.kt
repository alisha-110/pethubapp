package com.example.tailwaggers.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tailwaggers.activities.AllProductActivity
import com.example.tailwaggers.adapter.BestSellerAdapter
import com.example.tailwaggers.adapter.CategoryAdapter
import com.example.tailwaggers.adapter.FeaturedAdapter
import com.example.tailwaggers.databinding.FragmentHomeBinding
import com.example.tailwaggers.model.Category
import com.example.tailwaggers.model.Food
import com.example.tailwaggers.util.UtilObject
import com.google.android.gms.common.Feature
import com.google.firebase.firestore.FirebaseFirestore


class HomeFragment : Fragment() {
    //category
    private lateinit var categoryAdapter: CategoryAdapter
    var categoryList = mutableListOf<Category>()

    //featured
    private lateinit var featuredAdapter: FeaturedAdapter
    var featuredList = mutableListOf<Food>()

    //bestseller
    private lateinit var bestsellerAdapter: BestSellerAdapter
    var bestsellerList = mutableListOf<Food>()

    private lateinit var firebaseFirestore: FirebaseFirestore
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val view = binding.root

        firebaseFirestore = FirebaseFirestore.getInstance()

        initRecyclerView()
        navigationOfViews()

        getCategoryDataFromFireStore()
        getFeaturedDataFromFireStore()
        getBestSellerDataFromFireStore()

        return view

    }

    private fun navigationOfViews() {

        binding.tvSeeAllCategories.setOnClickListener {
            UtilObject.screenNavigation(
                requireContext(),
                AllProductActivity::class.java
            )
        }
        binding.tvSeeAllFeatured.setOnClickListener {
            UtilObject.screenNavigation(
                requireContext(),
                AllProductActivity::class.java
            )
        }
        binding.tvSeeAllBestSeller.setOnClickListener {
            UtilObject.screenNavigation(
                requireContext(),
                AllProductActivity::class.java
            )
        }
    }

    private fun getBestSellerDataFromFireStore() {
        firebaseFirestore.collection("BestSeller").get()
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    for (document in task.result) {

                        val bestseller = document.toObject(Food::class.java)
                        bestsellerList.add(bestseller)
                        bestsellerAdapter.notifyItemInserted(document.data.size)
                    }
                } else {
                    Toast.makeText(
                        requireContext(),
                        "Error Getting Document!", Toast.LENGTH_SHORT
                    ).show()
                }
            }

    }

    private fun getFeaturedDataFromFireStore() {
        firebaseFirestore.collection("Featured")
            .get().addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    for (document in task.result) {

                        val featured = document.toObject(Food::class.java)
                        featuredList.add(featured)
                        featuredAdapter.notifyItemInserted(document.data.size)
                    }
                } else {
                    Toast.makeText(
                        requireContext(),
                        "Error Getting Document!", Toast.LENGTH_SHORT
                    ).show()
                }
            }
    }

    private fun getCategoryDataFromFireStore() {
        firebaseFirestore.collection("Category")
            .get().addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    for (document in task.result) {

                        val category = document.toObject(Category::class.java)
                        categoryList.add(category)
                        categoryAdapter.notifyItemInserted(document.data.size)
                    }
                } else {
                    Toast.makeText(
                        requireContext(),
                        "Error Getting Document!", Toast.LENGTH_SHORT
                    ).show()
                }
            }
    }

    private fun initRecyclerView() {
        //category
        categoryAdapter = CategoryAdapter(requireContext(), categoryList)
        binding.rvCategories.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL, false
        )

        binding.rvCategories.adapter = categoryAdapter


        //featured
        featuredAdapter = FeaturedAdapter(requireContext(), featuredList)
        binding.rvFeatured.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL, false
        )

        binding.rvFeatured.adapter = featuredAdapter

        //bestseller
        bestsellerAdapter = BestSellerAdapter(requireContext(), bestsellerList)
        binding.rvBestSeller.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL, false
        )

        binding.rvBestSeller.adapter = bestsellerAdapter

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}



