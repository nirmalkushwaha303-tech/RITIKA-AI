
package com.ritika.ai

import android.app.Activity
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.RecognizerIntent
import android.content.Intent
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech
    private lateinit var chat: TextView
    private lateinit var input: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this, this)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(24, 35, 24, 24)
        layout.setBackgroundColor(Color.rgb(18, 15, 35))

        val title = TextView(this)
        title.text = "✨ RITIKA AI"
        title.textSize = 32f
        title.gravity = Gravity.CENTER
        title.setTextColor(Color.WHITE)
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Your Personal AI Assistant"
        subtitle.textSize = 15f
        subtitle.gravity = Gravity.CENTER
        subtitle.setTextColor(Color.LTGRAY)
        layout.addView(subtitle)

        chat = TextView(this)
        chat.text = "\nनमस्ते! मैं रितिका हूँ। ❤️\nआपकी क्या मदद करूँ?"
        chat.textSize = 19f
        chat.setTextColor(Color.WHITE)
        chat.setPadding(12, 35, 12, 35)
        layout.addView(chat)

        input = EditText(this)
        input.hint = "मुझसे कुछ पूछिए..."
        input.setTextColor(Color.WHITE)
        input.setHintTextColor(Color.LTGRAY)
        layout.addView(input)

        val send = Button(this)
        send.text = "Send"
        layout.addView(send)

        val mic = Button(this)
        mic.text = "🎤 बोलकर बात करें"
        layout.addView(mic)

        send.setOnClickListener {
            val message = input.text.toString()
            if (message.isNotBlank()) {
                chat.text = "आप: $message\n\nरितिका: Gemini AI जल्द जुड़ेगा!"
                input.text.clear()
            }
        }

        mic.setOnClickListener {
            try {
                val intent = Intent(
                    RecognizerIntent.ACTION_RECOGNIZE_SPEECH
                )
                intent.putExtra(
                    RecognizerIntent.EXTRA_LANGUAGE,
                    "hi-IN"
                )
                intent.putExtra(
                    RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                )
                startActivityForResult(intent, 101)
            } catch (e: Exception) {
                chat.text = "आवाज की सुविधा उपलब्ध नहीं है।"
            }
        }

        setContentView(layout)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale("hi", "IN")
        }
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 101 && resultCode == RESULT_OK) {
            val result = data?.getStringArrayListExtra(
                RecognizerIntent.EXTRA_RESULTS
            )
            val spoken = result?.firstOrNull() ?: ""
            input.setText(spoken)
        }
    }

    override fun onDestroy() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        super.onDestroy()
    }
}
