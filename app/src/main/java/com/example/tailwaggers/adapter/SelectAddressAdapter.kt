package com.example.tailwaggers.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.tailwaggers.R
import com.example.tailwaggers.activities.SelectAddressActivity
import com.example.tailwaggers.model.SelectedAddress

class SelectAddressAdapter(
    val context: SelectAddressActivity,
    var addressList: List<SelectedAddress>
) : RecyclerView.Adapter<SelectAddressAdapter.SelectAddressViewHolder>() {

    class SelectAddressViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val addressTv : TextView = itemView.findViewById(R.id.tv_address)
        val selectRbAddress: RadioButton = itemView.findViewById(R.id.rb_select)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SelectAddressViewHolder {
        val view: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.rv_select_address_row_item, parent, false)

        return SelectAddressViewHolder(view)


    }

    override fun getItemCount(): Int {

        return addressList.size
    }
    override fun onBindViewHolder(holder: SelectAddressViewHolder, position: Int) {
        val address = addressList[position]

        holder.addressTv.text = address.address
        holder.selectRbAddress.isChecked = address.isSelected
        holder.selectRbAddress.setOnClickListener {

            for (selectedAddress in addressList) {
                selectedAddress.isSelected = false
            }
            address.isSelected = true
            notifyDataSetChanged()

        }

    }

    fun getSelectedAddress(): SelectedAddress? {

        return addressList.firstOrNull { it.isSelected }

    }
}