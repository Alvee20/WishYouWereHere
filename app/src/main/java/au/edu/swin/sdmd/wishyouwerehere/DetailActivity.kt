package au.edu.swin.sdmd.wishyouwerehere

import android.os.Bundle
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Unpack the Location object from the Intent (open the envelope)
        val location = intent.getParcelableExtra<Location>("location_data")

        // Populate the detail screen using the location data
        location?.let {
            findViewById<ImageView>(R.id.detailImage).setImageResource(it.imageResId)
            findViewById<TextView>(R.id.detailName).text = it.name
            findViewById<TextView>(R.id.detailCity).text = it.city
            findViewById<TextView>(R.id.detailDate).text = it.lastVisited
            findViewById<RatingBar>(R.id.detailRating).rating = it.rating
        }
    }
}