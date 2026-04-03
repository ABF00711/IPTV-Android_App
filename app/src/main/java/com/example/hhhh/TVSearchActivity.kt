package com.example.hhhh

import android.os.Bundle
import androidx.fragment.app.FragmentActivity

class TVSearchActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tv_search)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.search_fragment, TVSearchFragment())
                .commit()
        }
    }
}