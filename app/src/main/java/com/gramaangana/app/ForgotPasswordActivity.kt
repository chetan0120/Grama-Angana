package com.gramaangana.app

import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    private lateinit var btnSendReset: Button
    private lateinit var tvTimer: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_forgot_password)

        auth = FirebaseAuth.getInstance()

        val etEmail =
            findViewById<EditText>(R.id.etForgotEmail)

        btnSendReset =
            findViewById(R.id.btnSendReset)

        tvTimer =
            findViewById(R.id.tvTimer)

        btnSendReset.setOnClickListener {

            val email =
                etEmail.text.toString().trim()

            if (email.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter Email",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            auth.sendPasswordResetEmail(email)
                .addOnCompleteListener {

                    if (it.isSuccessful) {

                        Toast.makeText(
                            this,
                            "Reset Link Sent",
                            Toast.LENGTH_LONG
                        ).show()

                        startTimer()

                    } else {

                        Toast.makeText(
                            this,
                            it.exception?.message,
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
        }
    }

    private fun startTimer() {

        btnSendReset.isEnabled = false

        object : CountDownTimer(60000, 1000) {

            override fun onTick(millisUntilFinished: Long) {

                val seconds =
                    millisUntilFinished / 1000

                tvTimer.text =
                    "Resend available in $seconds sec"
            }

            override fun onFinish() {

                tvTimer.text =
                    "You can resend now"

                btnSendReset.isEnabled = true
            }

        }.start()
    }
}