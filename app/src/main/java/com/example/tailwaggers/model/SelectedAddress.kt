package com.example.tailwaggers.model

import android.os.Parcel
import android.os.Parcelable

data class SelectedAddress(
    var address: String? = null,
    var isSelected: Boolean = false
): Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString(),
        parcel.readByte() != 0.toByte()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(address)
        parcel.writeByte(if (isSelected) 1 else 0)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<SelectedAddress> {
        override fun createFromParcel(parcel: Parcel): SelectedAddress {
            return SelectedAddress(parcel)
        }

        override fun newArray(size: Int): Array<SelectedAddress?> {
            return arrayOfNulls(size)
        }
    }
}
