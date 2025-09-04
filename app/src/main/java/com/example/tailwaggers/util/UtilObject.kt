package com.example.tailwaggers.util

import android.content.Context
import android.content.Intent
import android.os.Parcelable
import androidx.appcompat.app.AppCompatActivity
import com.example.tailwaggers.R
import java.io.Serializable

object UtilObject {

    fun screenNavigation(context: Context, destination: Class<*>?) {
        val intent = Intent(context, destination)
        context.startActivity(intent)
    }
    fun screenNavigationWithDataPassing(
        context: Context,
        destination: Class<*>?,
        key: String, value: String?) {

        val intent = Intent(context, destination)

        intent.putExtra(key, value)
        context.startActivity(intent)
    }

    fun screenNavigationWithDataPassingSerialize(context: Context,
                                                 destination: Class<*>?,
                                                 key: String?,
                                                 value: Serializable?) {
        val intent = Intent(context, destination)
        intent.putExtra(key, value)
        context.startActivity(intent)


    }


    fun screenNavigationWithDataPassing(context: Context, destination: Class<*>?,
                                        key: String?, value: Parcelable){

        val intent = Intent(context, destination)
        intent.putExtra(key, value)
        context.startActivity(intent)


    }

    fun setUpCustomToolBar(activity: AppCompatActivity) {
        val toolbar = activity.findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar_custom)
        activity.setSupportActionBar(toolbar)

        val actionBar = activity.supportActionBar
        if (actionBar != null){
            actionBar.title =""
            actionBar.setDisplayHomeAsUpEnabled(true)
        }
        toolbar.setNavigationOnClickListener {
            activity.onBackPressedDispatcher.onBackPressed()
            activity.finish()
        }

    }
}