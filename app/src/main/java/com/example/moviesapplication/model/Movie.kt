package com.example.moviesapplication.model

import android.annotation.SuppressLint
import android.os.Parcel
import android.os.Parcelable


@SuppressLint("ParcelCreator")
data class Movie(
    var image: String?,
    var name: String?,
    var details: String?,
    var category: String?
) :
    Parcelable {

    constructor(parcel: Parcel) : this(
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString()
    )

    override fun describeContents(): Int {
        return 0
    }

    override fun writeToParcel(p0: Parcel, p1: Int) {
        p0.writeString(image)
        p0.writeString(name)
        p0.writeString(details)
        p0.writeString(category)
    }

    companion object {
        const val TABLE_NAME = "listFilm"
        const val COL_IMAGE = "image"
        const val COL_NAME = "name"
        const val COL_DETAILS = "details"
        const val COL_CATEGORY = "category"

        const val TABLE_CREATE =
            "CREATE TABLE $TABLE_NAME (" +
                    "$COL_IMAGE TEXT, " +
                    "$COL_NAME TEXT, " +
                    "$COL_DETAILS TEXT, " +
                    "$COL_CATEGORY TEXT)"
    }

}
  //data class movie_list (var id:Int,var image:Int,var name:String,var details: String,var rating:Float){
