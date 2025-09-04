package com.example.tailwaggers.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tailwaggers.R
import com.example.tailwaggers.activities.HomeActivity
import com.example.tailwaggers.activities.ProductDetailsActivity
import com.example.tailwaggers.databinding.RvProductSearchItemRowBinding
import com.example.tailwaggers.model.Food
import com.example.tailwaggers.util.UtilObject



class AllProductAdapter(var context: Context, var allProductsList: List<Food>)
    : RecyclerView.Adapter<AllProductAdapter.AllProductViewHolder>() {



    class AllProductViewHolder(binding: RvProductSearchItemRowBinding)
        : RecyclerView.ViewHolder(binding.root) {
            var binding: RvProductSearchItemRowBinding = binding
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AllProductViewHolder {
        val binding: RvProductSearchItemRowBinding = RvProductSearchItemRowBinding
            .inflate(LayoutInflater.from(context), parent, false)

        return AllProductViewHolder(binding)

    }

    override fun getItemCount(): Int {
        return allProductsList.size
    }
    override fun onBindViewHolder(holder: AllProductViewHolder, position: Int) {
        val allProducts = allProductsList[position]
        holder.binding.tvProductName.text = allProducts.foodName
        val strPrice = allProducts.foodPrice.toString()
        val priceWithSymbol = holder.itemView.context.getString(R.string.rupee_sign, strPrice)
        holder.binding.tvProductPrice.text = priceWithSymbol

        if (context !is HomeActivity) {
            val drawableRes = context.resources.getIdentifier(allProducts.foodDrawableName,
                "drawable", context.packageName)
            holder.binding.ivProductImage.setImageResource(drawableRes)
        } else {
            val drawableRes = context.resources.getIdentifier(allProducts.foodDrawableName,
                "drawable", context.packageName)
            holder.binding.ivProductImage.setImageResource(drawableRes)
        }

        holder.binding.cvRowItem.setOnClickListener {
            UtilObject.screenNavigationWithDataPassing(context,
                ProductDetailsActivity::class.java,
                "productDetails", allProducts)
        }
    }
}