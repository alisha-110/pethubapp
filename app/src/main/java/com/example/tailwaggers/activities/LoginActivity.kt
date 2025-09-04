package com.example.tailwaggers.activities

import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tailwaggers.R
import com.example.tailwaggers.databinding.ActivityLoginBinding
import com.example.tailwaggers.util.UtilObject
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class LoginActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var binding: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = Firebase.auth

        navigationOfViews()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun navigationOfViews() {
        binding.btnLogin.setOnClickListener {
            loginValidation()
        }
            binding.tvSignUp.setOnClickListener {
                UtilObject.screenNavigation(
                    this@LoginActivity,
                    SignUpActivity::class.java
                )
            }
    }

    private fun loginValidation() {
        val userEmail = binding.etEmailLogin.text.toString().trim()
        val userPassword = binding.etPasswordLogin.text.toString().trim()

        if (userEmail.isEmpty() && userPassword.isEmpty()) {
            Toast.makeText(this,
                "please enter your email and password",
                Toast.LENGTH_LONG).show()

        } else if (userEmail.isEmpty()) {
            Toast.makeText(
                this,
                "please enter your email",
                Toast.LENGTH_LONG
            ).show()

        } else if (userPassword.isEmpty()) {
            Toast.makeText(this,
                "please enter your password",
                Toast.LENGTH_LONG).show()

        } else if (!Patterns.EMAIL_ADDRESS.matcher(userEmail).matches()) {
            Toast.makeText(this,
                "please enter valid email",
                Toast.LENGTH_LONG).show()

        } else if (userPassword.length < 6) {
            Toast.makeText(this,
                "please enter at least 6 characters",
                Toast.LENGTH_LONG).show()
        } else {
            auth.signInWithEmailAndPassword(userEmail, userPassword)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {

                        Toast.makeText(
                            this, "Logged in", Toast.LENGTH_SHORT).show()
                        UtilObject.screenNavigation(
                            this@LoginActivity,
                            HomeActivity::class.java
                        )

                    } else {
                        // If sign in fails, display a message to the user.
                        Toast.makeText(
                            baseContext,
                            "Authentication failed.",
                            Toast.LENGTH_SHORT,
                        ).show()
                    }
                }
        }

    }
}