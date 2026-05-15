package com.gramaangana.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SchemeDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_scheme_details)

        val tvTitle =
            findViewById<TextView>(R.id.tvSchemeTitle)

        val tvDetails =
            findViewById<TextView>(R.id.tvSchemeDetails)

        val btnApply =
            findViewById<Button>(R.id.btnApply)

        val schemeName =
            intent.getStringExtra("schemeName")

        when (schemeName) {

            "PM Kisan Scheme" -> {

                tvTitle.text = "PM Kisan Scheme"

                tvDetails.text =
                    "Provides ₹6000 yearly financial support to farmers in 3 installments."

                btnApply.setOnClickListener {

                    openWebsite(
                        "https://pmkisan.gov.in/"
                    )
                }
            }

            "Gruha Lakshmi Scheme" -> {

                tvTitle.text = "Gruha Lakshmi Scheme"

                tvDetails.text =
                    "Provides monthly financial assistance for women heads of families."

                btnApply.setOnClickListener {

                    openWebsite(
                        "https://sevasindhugs.karnataka.gov.in/"
                    )
                }
            }

            "Crop Insurance" -> {

                tvTitle.text = "Crop Insurance"

                tvDetails.text =
                    "Protects farmers from crop loss due to natural disasters."

                btnApply.setOnClickListener {

                    openWebsite(
                        "https://pmfby.gov.in/"
                    )
                }
            }

            "Farmer Subsidy" -> {

                tvTitle.text = "Farmer Subsidy"

                tvDetails.text =
                    "Government subsidies for seeds, fertilizers, and farming equipment."

                btnApply.setOnClickListener {

                    openWebsite(
                        "https://agrimachinery.nic.in/"
                    )
                }
            }

            "Student Scholarship" -> {

                tvTitle.text = "Student Scholarship"

                tvDetails.text =
                    "Financial support for students pursuing education."

                btnApply.setOnClickListener {

                    openWebsite(
                        "https://scholarships.gov.in/"
                    )
                }
            }

            "Free Electricity Scheme" -> {

                tvTitle.text = "Free Electricity Scheme"

                tvDetails.text =
                    "Provides free or subsidized electricity for eligible families."

                btnApply.setOnClickListener {

                    openWebsite(
                        "https://bescom.karnataka.gov.in/"
                    )
                }
            }

            "Housing Scheme" -> {

                tvTitle.text = "Housing Scheme"

                tvDetails.text =
                    "Affordable housing support for rural and urban families."

                btnApply.setOnClickListener {

                    openWebsite(
                        "https://pmaymis.gov.in/"
                    )
                }
            }

            "Pension Scheme" -> {

                tvTitle.text = "Pension Scheme"

                tvDetails.text =
                    "Monthly pension support for elderly and workers."

                btnApply.setOnClickListener {

                    openWebsite(
                        "https://maandhan.in/"
                    )
                }
            }
        }
    }

    private fun openWebsite(url: String) {

        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse(url)
        )

        startActivity(intent)
    }
}