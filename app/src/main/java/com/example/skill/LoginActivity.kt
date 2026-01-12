package com.example.skill

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.skill.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ✅ Sign In
        binding.btnSignIn.setOnClickListener {
            val username = binding.etUsername.text.toString()
            val password = binding.etPassword.text.toString()

            // Username 검사
            if (username.isBlank()) {
                toast("Username은 필수입니다")
                return@setOnClickListener
            }

            if (username.length < 4 || username.contains(" ")) {
                toast("Username은 4자 이상이며 공백이 없어야 합니다")
                return@setOnClickListener
            }

            // Password 검사
            if (password.isBlank()) {
                toast("Password는 필수입니다")
                return@setOnClickListener
            }

            if (password.length < 4) {
                toast("Password는 4자 이상이어야 합니다")
                return@setOnClickListener
            }

            // 로그인 API 호출
            loginApi(username, password)
        }

        // ✅ Sign Up
        binding.btnSignUp.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }

        // ✅ Password Reset
        binding.btnResetPassword.setOnClickListener {
            toast("해당 기능은 현재 준비 중입니다 😊")
        }
    }

    // 🔌 가짜 로그인 API
    private fun loginApi(username: String, password: String) {
        Handler(Looper.getMainLooper()).postDelayed({
            // 로그인 성공 처리
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }, 1000)
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
