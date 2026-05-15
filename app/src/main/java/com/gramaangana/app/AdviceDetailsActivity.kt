package com.gramaangana.app

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AdviceDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_advice_details
        )

        val tvTitle =
            findViewById<TextView>(
                R.id.tvTitle
            )

        val tvDetails =
            findViewById<TextView>(
                R.id.tvDetails
            )

        val type =
            intent.getStringExtra("type")

        when (type) {

            "crop" -> {

                tvTitle.text =
                    "Best Crops By Season"

                tvDetails.text =
                    """
🌧 Rainy Season:
Paddy, Maize, Ragi

☀ Summer Season:
Tomato, Chilli, Watermelon

❄ Winter Season:
Wheat, Potato, Onion
                    """.trimIndent()
            }

            "irrigation" -> {

                tvTitle.text =
                    "Irrigation Advice"

                tvDetails.text =
                    """
💧 Use drip irrigation.

💧 Water crops morning/evening.

💧 Avoid overwatering.
                    """.trimIndent()
            }

            "organic" -> {

                tvTitle.text =
                    "Organic Farming"

                tvDetails.text =
                    """
🌱 Use cow urine mixture.

🌱 Neem oil controls pests.

🌱 Use compost naturally.
                    """.trimIndent()
            }

            "disease" -> {

                tvTitle.text =
                    "Disease Prevention"

                tvDetails.text =
                    """
🐛 Remove infected leaves.

🐛 Spray neem oil weekly.

🐛 Keep soil healthy.
                    """.trimIndent()
            }
        }
    }
}