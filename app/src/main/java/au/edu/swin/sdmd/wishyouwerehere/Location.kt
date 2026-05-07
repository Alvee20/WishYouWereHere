package au.edu.swin.sdmd.wishyouwerehere

import android.os.Parcel
import android.os.Parcelable

data class Location(
    val name: String,
    val city: String,
    val lastVisited: String,
    val rating: Float,
    val imageResId: Int
) : Parcelable {

    // PACKING: flatten the object into a Parcel (the "envelope")
    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(name)
        parcel.writeString(city)
        parcel.writeString(lastVisited)
        parcel.writeFloat(rating)
        parcel.writeInt(imageResId)
    }

    override fun describeContents(): Int = 0

    // UNPACKING: rebuild the object from a Parcel
    companion object CREATOR : Parcelable.Creator<Location> {
        override fun createFromParcel(parcel: Parcel): Location {
            return Location(
                name = parcel.readString() ?: "",
                city = parcel.readString() ?: "",
                lastVisited = parcel.readString() ?: "",
                rating = parcel.readFloat(),
                imageResId = parcel.readInt()
            )
        }

        override fun newArray(size: Int): Array<Location?> {
            return arrayOfNulls(size)
        }
    }
}