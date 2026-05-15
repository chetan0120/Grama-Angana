package com.gramaangana.app

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class GovernmentSchemesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_government_schemes
        )

        val listView =
            findViewById<ListView>(
                R.id.listSchemes
            )

        val schemes = arrayOf(

            "PM Kisan Scheme",
            "Gruha Lakshmi Scheme",
            "Crop Insurance",
            "Farmer Subsidy",
            "Student Scholarship",
            "Free Electricity Scheme",
            "Housing Scheme",
            "Pension Scheme"

        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            schemes
        )

        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->

            val intent = Intent(
                this,
                SchemeDetailsActivity::class.java
            )

            intent.putExtra(
                "schemeName",
                schemes[position]
            )

            startActivity(intent)
        }
    }
}