package com.example.tailwaggers.model

import android.os.Parcel
import android.os.Parcelable

data class Food(
    var documentId: String? = null,
    var foodName: String? = null,
    var foodDescription: String? = null,
    var foodDrawableName: String? = null,
    var categoryType: String? = null,
    var foodPrice: Int? = null,
    var foodQuantity: Int? = null,
    var foodRating: Float? = null,
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Float::class.java.classLoader) as? Float
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(documentId)
        parcel.writeString(foodName)
        parcel.writeString(foodDescription)
        parcel.writeString(foodDrawableName)
        parcel.writeString(categoryType)
        parcel.writeValue(foodPrice)
        parcel.writeValue(foodQuantity)
        parcel.writeValue(foodRating)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Food> {
        override fun createFromParcel(parcel: Parcel): Food {
            return Food(parcel)
        }

        override fun newArray(size: Int): Array<Food?> {
            return arrayOfNulls(size)
        }
    }
}