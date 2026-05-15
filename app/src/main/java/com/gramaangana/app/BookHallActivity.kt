package com.gramaangana.app

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase
import java.util.*

class BookHallActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_book_hall)

        val spinnerHall =
            findViewById<Spinner>(R.id.spinnerHall)

        val etName =
            findViewById<EditText>(R.id.etName)

        val etDate =
            findViewById<EditText>(R.id.etDate)

        val etTime =
            findViewById<EditText>(R.id.etTime)

        val etPurpose =
            findViewById<EditText>(R.id.etPurpose)

        val btnBook =
            findViewById<Button>(R.id.btnBook)

        // AVAILABLE HALLS
        val halls = arrayOf(
            "Grama Angana Hall",
            "Community Center Hall",
            "Village Meeting Hall",
            "Youth Training Hall"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            halls
        )

        spinnerHall.adapter = adapter

        // DATE PICKER
        etDate.setOnClickListener {

            val calendar = Calendar.getInstance()

            DatePickerDialog(
                this,
                { _, y, m, d ->

                    etDate.setText(
                        "$d/${m + 1}/$y"
                    )

                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        // TIME PICKER
        etTime.setOnClickListener {

            val calendar = Calendar.getInstance()

            TimePickerDialog(
                this,
                { _, h, m ->

                    etTime.setText("$h:$m")

                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
            ).show()
        }

        // BOOK HALL
        btnBook.setOnClickListener {

            val selectedHall =
                spinnerHall.selectedItem.toString()

            val name =
                etName.text.toString()

            val date =
                etDate.text.toString()

            val time =
                etTime.text.toString()

            val purpose =
                etPurpose.text.toString()

            val bookingId =
                FirebaseDatabase.getInstance()
                    .reference
                    .child("Bookings")
                    .push()
                    .key!!

            val bookingMap =
                HashMap<String, String>()

            bookingMap["hall"] = selectedHall
            bookingMap["name"] = name
            bookingMap["date"] = date
            bookingMap["time"] = time
            bookingMap["purpose"] = purpose

            FirebaseDatabase.getInstance()
                .reference
                .child("Bookings")
                .child(bookingId)
                .setValue(bookingMap)
                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Hall Booked Successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }
        }
    }
}