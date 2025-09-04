package com.example.tailwaggers.activities

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tailwaggers.R
import com.example.tailwaggers.databinding.ActivitySignUpBinding
import com.example.tailwaggers.util.UtilObject
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class SignUpActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var binding: ActivitySignUpBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySignUpBinding.inflate(layoutInflater)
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
        binding.btnSignUp.setOnClickListener {
            signUpValidation()
        }
            binding.tvLogIn.setOnClickListener {
                UtilObject.screenNavigation(
                    this@SignUpActivity,
                    LoginActivity::class.java
                )
            }


    }

    private fun signUpValidation() {

        val userName = binding.etNameSignName.text.toString().trim()
        val userEmail = binding.etEmailSignUp.text.toString().trim()
        val userPassword = binding.etPasswordSignup.text.toString().trim()

        if (userName.isEmpty() && userEmail.isEmpty() && userPassword.isEmpty()) {
            Toast.makeText(this,
                "please fill all the details",
                Toast.LENGTH_SHORT,).show()

        } else if (userName.isEmpty()) {
            Toast.makeText(
                baseContext,
                "please enter the name",
                Toast.LENGTH_SHORT
            ).show()
        } else if (userEmail.isEmpty()) {
            Toast.makeText(
                this,
                "please enter your email",
                Toast.LENGTH_SHORT
            ).show()
        } else if (userPassword.isEmpty()) {
            Toast.makeText(
                this,
                "please enter your password",
                Toast.LENGTH_SHORT).show()

        } else if (userPassword.length < 6) {
            Toast.makeText(
                this,
                "please enter at least 6 characters",
                Toast.LENGTH_SHORT
            ).show()
        } else {
            auth.createUserWithEmailAndPassword(userEmail, userPassword)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(
                            baseContext,
                            "Registered Successfully.",
                            Toast.LENGTH_SHORT,
                        ).show()
                        UtilObject.screenNavigation(
                            this@SignUpActivity,
                            LoginActivity::class.java
                        )
                    } else {
                        Toast.makeText(
                            baseContext,
                            "Authentication Failed.",
                            Toast.LENGTH_SHORT,).show()
                    }
                }
        }
    }
}

