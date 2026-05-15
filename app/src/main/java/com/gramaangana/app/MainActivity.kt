package com.gramaangana.app

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // LOGO IMAGE
        val imgLogo =
            findViewById<ImageView>(
                R.id.imgLogo
            )

        // BOOK HALL
        val cardBookHall =
            findViewById<LinearLayout>(
                R.id.cardBookHall
            )

        // GOVERNMENT SCHEMES
        val cardSchemes =
            findViewById<LinearLayout>(
                R.id.cardSchemes
            )

        // FARMING ADVICE
        val cardFarming =
            findViewById<LinearLayout>(
                R.id.cardFarming
            )

        // MARKET PRICES
        val cardMarket =
            findViewById<LinearLayout>(
                R.id.cardMarket
            )

        // EVENTS
        val cardEvents =
            findViewById<LinearLayout>(
                R.id.cardEvents
            )

        // AI ASSISTANT
        val cardAI =
            findViewById<LinearLayout>(
                R.id.cardAI
            )

        // LOGO CLICK (Opens Profile)
        imgLogo.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ProfileActivity::class.java
                )
            )
        }

        // BOOK HALL CLICK
        cardBookHall.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    BookHallActivity::class.java
                )
            )
        }

        // GOVT SCHEMES CLICK
        cardSchemes.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    GovernmentSchemesActivity::class.java
                )
            )
        }

        // FARMING CLICK
        cardFarming.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    FarmingAdviceActivity::class.java
                )
            )
        }

        // MARKET CLICK
        cardMarket.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    MarketPricesActivity::class.java
                )
            )
        }

        // EVENTS CLICK
        cardEvents.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    EventsActivity::class.java
                )
            )
        }

        // AI CLICK
        cardAI.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AIAssistantActivity::class.java
                )
            )
        }
    }
}