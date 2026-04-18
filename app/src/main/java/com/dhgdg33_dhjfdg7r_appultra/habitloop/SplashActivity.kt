package com.dhgdg33_dhjfdg7r_appultra.habitloop

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val ivLogo = findViewById<ImageView>(R.id.ivLogo)

        // Logo pop-up animation
        ivLogo.alpha = 0f
        ivLogo.scaleX = 0f
        ivLogo.scaleY = 0f
        ivLogo.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(800).start()

        // Typing effect
        lifecycleScope.launch {
            val text = "HabitLoop"
            for (i in 0..text.length) {
                tvTitle.text = text.substring(0, i)
                delay(150)
            }
        }

        // Navigate to MainActivity after 3 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 3000)
    }
}
