package com.gramaangana.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.database.FirebaseDatabase

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var googleSignInClient: GoogleSignInClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()

        // CHECK IF USER ALREADY LOGGED IN
        if (auth.currentUser != null) {

            val userId = auth.currentUser!!.uid

            FirebaseDatabase.getInstance()
                .getReference("Users")
                .child(userId)
                .get()
                .addOnSuccessListener {

                    if (it.exists()) {

                        startActivity(
                            Intent(
                                this,
                                MainActivity::class.java
                            )
                        )

                    } else {

                        startActivity(
                            Intent(
                                this,
                                ProfileActivity::class.java
                            )
                        )
                    }

                    finish()
                }
        }

        val etEmail =
            findViewById<EditText>(R.id.etEmail)

        val etPassword =
            findViewById<EditText>(R.id.etPassword)

        val btnLogin =
            findViewById<Button>(R.id.btnLogin)

        val btnRegister =
            findViewById<Button>(R.id.btnRegister)

        val btnForgot =
            findViewById<Button>(R.id.btnForgot)

        val btnGoogle =
            findViewById<Button>(R.id.btnGoogle)

        // GOOGLE CONFIG
        val gso = GoogleSignInOptions.Builder(
            GoogleSignInOptions.DEFAULT_SIGN_IN
        )
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()

        googleSignInClient =
            GoogleSignIn.getClient(this, gso)

        // LOGIN
        btnLogin.setOnClickListener {

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter Email and Password",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(
                email,
                password
            ).addOnCompleteListener {

                if (it.isSuccessful) {

                    val userId = auth.currentUser!!.uid

                    FirebaseDatabase.getInstance()
                        .getReference("Users")
                        .child(userId)
                        .get()
                        .addOnSuccessListener {

                            if (it.exists()) {

                                startActivity(
                                    Intent(
                                        this,
                                        MainActivity::class.java
                                    )
                                )

                            } else {

                                startActivity(
                                    Intent(
                                        this,
                                        ProfileActivity::class.java
                                    )
                                )
                            }

                            finish()
                        }

                } else {

                    Toast.makeText(
                        this,
                        it.exception?.message,
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }

        // REGISTER PAGE
        btnRegister.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    RegisterActivity::class.java
                )
            )
        }

        // FORGOT PASSWORD PAGE
        btnForgot.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ForgotPasswordActivity::class.java
                )
            )
        }

        // GOOGLE SIGN-IN
        btnGoogle.setOnClickListener {

            val signInIntent =
                googleSignInClient.signInIntent

            launcher.launch(signInIntent)
        }
    }

    private val launcher =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->

            val task =
                GoogleSignIn.getSignedInAccountFromIntent(
                    result.data
                )

            if (task.isSuccessful) {

                val account = task.result

                val credential =
                    GoogleAuthProvider.getCredential(
                        account.idToken,
                        null
                    )

                auth.signInWithCredential(credential)
                    .addOnCompleteListener {

                        if (it.isSuccessful) {

                            val userId =
                                auth.currentUser!!.uid

                            FirebaseDatabase.getInstance()
                                .getReference("Users")
                                .child(userId)
                                .get()
                                .addOnSuccessListener {

                                    if (it.exists()) {

                                        startActivity(
                                            Intent(
                                                this,
                                                MainActivity::class.java
                                            )
                                        )

                                    } else {

                                        startActivity(
                                            Intent(
                                                this,
                                                ProfileActivity::class.java
                                            )
                                        )
                                    }

                                    finish()
                                }

                        } else {

                            Toast.makeText(
                                this,
                                "Firebase Auth Failed",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }

            } else {

                Toast.makeText(
                    this,
                    "Google Sign-In Failed",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
}