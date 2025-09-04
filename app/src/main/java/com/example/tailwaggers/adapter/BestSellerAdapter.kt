package com.example.tailwaggers.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.tailwaggers.R
import com.example.tailwaggers.activities.ProductDetailsActivity
import com.example.tailwaggers.model.Food
import com.example.tailwaggers.util.UtilObject

class BestSellerAdapter(var context: Context,
    private var bestSellerList: MutableList<Food>)
    : RecyclerView.Adapter<BestSellerAdapter.BestSellerViewHolder>()  {



    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BestSellerViewHolder {
        val view: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.rv_bestseller_item_row, parent, false)

        return BestSellerViewHolder(view)

    }



    override fun onBindViewHolder(holder: BestSellerViewHolder, position: Int) {

        val bestSeller = bestSellerList[position]
        val drawableRes = context.resources.getIdentifier(bestSeller.foodDrawableName,
            "drawable", context.packageName)

        holder.bestsellerImage.setImageResource(drawableRes)

        val strPrice = bestSeller.foodPrice.toString()

        val priceWithSymbol = holder.itemView.context.getString(R.string.rupee_sign, strPrice)
        holder.bestsellerFoodPrice.text = priceWithSymbol
        holder.bestsellerFoodName.text = bestSeller.foodName


        holder.flBestSeller.setOnClickListener {
            UtilObject.screenNavigationWithDataPassing(context,
                ProductDetailsActivity::class.java,
                "productDetails",bestSeller)
        }
    }

    override fun getItemCount(): Int {

        return bestSellerList.size

    }


    class BestSellerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val flBestSeller : FrameLayout = itemView.findViewById(R.id.fl_BestSeller_item_row)
        val bestsellerImage : ImageView = itemView.findViewById(R.id.iv_bestseller)
        val bestsellerFoodPrice : TextView = itemView.findViewById(R.id.tv_bestseller_food_price)
        val bestsellerFoodName : TextView = itemView.findViewById(R.id.tv_bestseller_food_name)


    }
}
