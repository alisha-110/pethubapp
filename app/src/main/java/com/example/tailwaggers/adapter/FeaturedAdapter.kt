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

class FeaturedAdapter(var context: Context,
                      private var featuredList: MutableList<Food>)
    : RecyclerView.Adapter<FeaturedAdapter.FeaturedViewHolder>() {



    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FeaturedViewHolder {
        val view: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.rv_featured_item_row, parent, false)

        return FeaturedViewHolder(view)
    }



    override fun onBindViewHolder(holder: FeaturedViewHolder, position: Int) {

        val featured = featuredList[position]
        val drawableRes = context.resources.getIdentifier(featured.foodDrawableName,"drawable",
            context.packageName)

        holder.featuredImage.setImageResource(drawableRes)

        val strPrice = featured.foodPrice.toString()

        val priceWithSymbol = holder.itemView.context.getString(R.string.rupee_sign, strPrice)
        holder.featuredFoodPrice.text = priceWithSymbol
        holder.featuredFoodName.text = featured.foodName.toString()

        holder.flFeatured.setOnClickListener {
            UtilObject.screenNavigationWithDataPassing(context,
                ProductDetailsActivity::class.java,
                "productDetails",featured)
        }

    }

    override fun getItemCount(): Int {

        return featuredList.size
    }

    class FeaturedViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){

        val flFeatured : FrameLayout = itemView.findViewById(R.id.fl_Featured_item_row)
        val featuredImage : ImageView = itemView.findViewById(R.id.iv_featured)
        val featuredFoodPrice : TextView = itemView.findViewById(R.id.tv_featured_food_price)
        val featuredFoodName : TextView = itemView.findViewById(R.id.tv_featured_food_name)


    }
}