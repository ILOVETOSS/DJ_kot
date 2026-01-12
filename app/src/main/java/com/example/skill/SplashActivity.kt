package com.example.skill

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.skill.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1️⃣ 바인딩 먼저
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 처음엔 안 보이게
        binding.logoImage.alpha = 0f
        binding.splashText.alpha = 0f

        // 2️⃣ 로고 페이드 인 (1.5초)
        binding.logoImage.animate()
            .alpha(1f)
            .setDuration(1500)
            .start()

        // 3️⃣ 2초 뒤 텍스트 페이드 인
        Handler(Looper.getMainLooper()).postDelayed({
            binding.splashText.visibility = View.VISIBLE
            binding.splashText.animate()
                .alpha(1f)
                .setDuration(1000)
                .start()
        }, 2000)

        // 4️⃣ 3.5초 뒤 로그인 화면 이동
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }, 3500)
    }
}
