package com.gramaangana.app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONArray
import org.json.JSONObject

class AIAssistantActivity : AppCompatActivity() {

    private lateinit var txtChat: TextView
    private lateinit var etQuestion: EditText
    private lateinit var btnAsk: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_assistant)

        txtChat = findViewById(R.id.txtChat)
        etQuestion = findViewById(R.id.etQuestion)
        btnAsk = findViewById(R.id.btnAsk)

        btnAsk.setOnClickListener {

            val question = etQuestion.text.toString().trim()

            if (question.isEmpty()) {
                txtChat.text = "Please enter a question."
                return@setOnClickListener
            }

            txtChat.text = "🤖 Thinking..."

            askAI(question)

            etQuestion.setText("")
        }
    }

    private fun askAI(question: String) {

        val url = "https://openrouter.ai/api/v1/chat/completions"

        val queue = Volley.newRequestQueue(this)

        val jsonBody = JSONObject().apply {

            // Model
            put("model", "google/gemini-2.5-flash")

            // Fix token limit issue
            put("max_tokens", 500)

            // User message
            put(
                "messages",
                JSONArray().put(
                    JSONObject().apply {
                        put("role", "user")
                        put("content", question)
                    }
                )
            )
        }

        val request = object : JsonObjectRequest(
            Request.Method.POST,
            url,
            jsonBody,

            { response ->

                try {

                    val answer =
                        response.getJSONArray("choices")
                            .getJSONObject(0)
                            .getJSONObject("message")
                            .getString("content")

                    txtChat.text =
                        "👨 You:\n\n$question\n\n🤖 AI:\n\n$answer"

                } catch (e: Exception) {

                    txtChat.text =
                        "Response Error:\n${e.message}"
                }
            },

            { error ->

                val errorText =
                    if (error.networkResponse != null)
                        String(error.networkResponse.data)
                    else
                        error.message ?: "Unknown error"

                txtChat.text =
                    "AI Error:\n\n$errorText"
            }
        ) {

            override fun getHeaders(): MutableMap<String, String> {

                return hashMapOf(
                    "Authorization" to
                            "Bearer ${Constants.OPENROUTER_API_KEY}",

                    "Content-Type" to
                            "application/json",

                    "HTTP-Referer" to
                            "https://github.com/gramaangana",

                    "X-Title" to
                            "GramaAngana"
                )
            }
        }

        queue.add(request)
    }
}