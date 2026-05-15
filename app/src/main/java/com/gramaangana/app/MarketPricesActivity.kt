package com.gramaangana.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MarketPricesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_market_prices
        )

        val fruits =
            findViewById<LinearLayout>(
                R.id.cardFruits
            )

        val vegetables =
            findViewById<LinearLayout>(
                R.id.cardVegetables
            )

        val grains =
            findViewById<LinearLayout>(
                R.id.cardGrains
            )

        val pulses =
            findViewById<LinearLayout>(
                R.id.cardPulses
            )

        val flowers =
            findViewById<LinearLayout>(
                R.id.cardFlowers
            )

        val spices =
            findViewById<LinearLayout>(
                R.id.cardSpices
            )

        fruits.setOnClickListener {

            openWebsite(
                "https://agmarknet.gov.in"
            )
        }

        vegetables.setOnClickListener {

            openWebsite(
                "https://agmarknet.gov.in"
            )
        }

        grains.setOnClickListener {

            openWebsite(
                "https://www.enam.gov.in/web/"
            )
        }

        pulses.setOnClickListener {

            openWebsite(
                "https://agmarknet.gov.in"
            )
        }

        flowers.setOnClickListener {

            openWebsite(
                "https://agmarknet.gov.in"
            )
        }

        spices.setOnClickListener {

            openWebsite(
                "https://agmarknet.gov.in"
            )
        }
    }

    private fun openWebsite(url: String) {

        val intent =
            Intent(
                Intent.ACTION_VIEW,
                Uri.parse(url)
            )

        startActivity(intent)
    }
}