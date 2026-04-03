// PlaybackActivity.kt - UPDATED
package com.example.hhhh

import android.os.Bundle
import androidx.fragment.app.FragmentActivity

class PlaybackActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.main_browse_fragment, PlaybackVideoFragment())
                .commit()
        }
    }

    companion object {
        const val MOVIE = "Movie"
        const val EPISODE = "Episode"
        const val TVSHOW = "TVShow"
    }
}