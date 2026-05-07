package au.edu.swin.sdmd.wishyouwerehere

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Create the list of locations (kept in memory, not on disk)
    private val locations = listOf(
        Location(
            name = "Lake Ledro",
            city = "Trentino, Italy",
            lastVisited = "20 June 2025",
            rating = 4.5f,
            imageResId = R.drawable.lake_italy
        ),
        Location(
            name = "Yarra River Walk",
            city = "Melbourne, VIC, Australia",
            lastVisited = "10 March 2026",
            rating = 4.0f,
            imageResId = R.drawable.yarra_river_day
        ),
        Location(
            name = "State Library Victoria",
            city = "Melbourne, VIC, Australia",
            lastVisited = "5 February 2026",
            rating = 5.0f,
            imageResId = R.drawable.state_library
        ),
        Location(
            name = "Southbank Promenade",
            city = "Melbourne, VIC, Australia",
            lastVisited = "15 April 2026",
            rating = 4.5f,
            imageResId = R.drawable.yarra_river_night
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Set up click listeners for each location
        setupClickListener(R.id.location1, locations[0])
        setupClickListener(R.id.location2, locations[1])
        setupClickListener(R.id.location3, locations[2])
        setupClickListener(R.id.location4, locations[3])
    }

    // Helper function to avoid repeating the same code 4 times
    private fun setupClickListener(viewId: Int, location: Location) {
        findViewById<LinearLayout>(viewId).setOnClickListener {
            // Create an Intent — the "envelope" to send data to DetailActivity
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra("location_data", location)
            }
            startActivity(intent)
        }
    }
}