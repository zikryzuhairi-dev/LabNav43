package com.example.labnav43

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private val viewModel: NavViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        viewModel.destination.observe(this) { navId ->
            showPage(navId)
        }
    }

    private fun showPage(navId: Int) {
        // Already showing this page (for example after rotation)? Do nothing.
        val current = supportFragmentManager.findFragmentById(R.id.pageContainer)
        if (current?.arguments?.getInt("NAV_ID") == navId) return
        val title = when (navId) {
            R.id.nav_profile -> "Profile"
            R.id.nav_settings -> "Settings"
            else -> "Home"
        }
        supportFragmentManager.beginTransaction()
            .replace(R.id.pageContainer, PageFragment.newInstance(title, navId))
            .commit()
    }
}
