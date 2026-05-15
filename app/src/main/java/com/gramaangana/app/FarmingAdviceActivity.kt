package com.gramaangana.app

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class FarmingAdviceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_farming_advice
        )

        val cardCrop =
            findViewById<LinearLayout>(
                R.id.cardCrop
            )

        val cardIrrigation =
            findViewById<LinearLayout>(
                R.id.cardIrrigation
            )

        val cardOrganic =
            findViewById<LinearLayout>(
                R.id.cardOrganic
            )

        val cardDisease =
            findViewById<LinearLayout>(
                R.id.cardDisease
            )

        cardCrop.setOnClickListener {

            openDetails("crop")
        }

        cardIrrigation.setOnClickListener {

            openDetails("irrigation")
        }

        cardOrganic.setOnClickListener {

            openDetails("organic")
        }

        cardDisease.setOnClickListener {

            openDetails("disease")
        }
    }

    private fun openDetails(type: String) {

        val intent = Intent(
            this,
            AdviceDetailsActivity::class.java
        )

        intent.putExtra("type", type)

        startActivity(intent)
    }
}