package com.gramaangana.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.github.dhaval2404.imagepicker.ImagePicker
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import de.hdodenhof.circleimageview.CircleImageView

class ProfileActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    private var imageUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_profile)

        auth = FirebaseAuth.getInstance()

        val imgProfile =
            findViewById<CircleImageView>(
                R.id.imgProfile
            )

        val btnChooseImage =
            findViewById<Button>(
                R.id.btnChooseImage
            )

        val spCountry =
            findViewById<Spinner>(R.id.spCountry)

        val countries = arrayOf(
            "🇮🇳 India (+91)",
            "🇺🇸 USA (+1)",
            "🇬🇧 UK (+44)",
            "🇨🇦 Canada (+1)",
            "🇦🇺 Australia (+61)",
            "🇩🇪 Germany (+49)",
            "🇫🇷 France (+33)",
            "🇯🇵 Japan (+81)"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            countries
        )

        spCountry.adapter = adapter

        val etName =
            findViewById<EditText>(R.id.etName)

        val etEmail =
            findViewById<EditText>(R.id.etEmail)

        val etPhone =
            findViewById<EditText>(R.id.etPhone)

        val etVillage =
            findViewById<EditText>(R.id.etVillage)

        val btnSave =
            findViewById<Button>(R.id.btnSaveProfile)

        val currentUser = auth.currentUser

        etEmail.setText(currentUser?.email)

        // IMAGE PICKER
        btnChooseImage.setOnClickListener {

            ImagePicker.with(this)
                .crop()
                .start()
        }

        // SAVE PROFILE
        btnSave.setOnClickListener {

            val userId =
                currentUser?.uid
                    ?: return@setOnClickListener

            val selectedCountry =
                spCountry.selectedItem.toString()

            val fullPhone =
                "$selectedCountry ${etPhone.text}"

            val user = User(
                etName.text.toString(),
                etEmail.text.toString(),
                fullPhone,
                etVillage.text.toString(),
                imageUri.toString()
            )

            FirebaseDatabase.getInstance()
                .getReference("Users")
                .child(userId)
                .setValue(user)
                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Profile Saved",
                        Toast.LENGTH_SHORT
                    ).show()

                    startActivity(
                        Intent(
                            this,
                            MainActivity::class.java
                        )
                    )

                    finish()
                }
                .addOnFailureListener {

                    Toast.makeText(
                        this,
                        "Failed To Save Profile",
                        Toast.LENGTH_LONG
                    ).show()
                }
        }
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(
            requestCode,
            resultCode,
            data
        )

        if (resultCode == RESULT_OK) {

            imageUri = data?.data

            val imgProfile =
                findViewById<CircleImageView>(
                    R.id.imgProfile
                )

            imgProfile.setImageURI(imageUri)
        }
    }
}