package com.merijaan.ai

import android.app.Activity
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private lateinit var chat: TextView
    private lateinit var input: EditText
    private var ttsReady = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 20)
            setBackgroundColor(Color.rgb(255, 242, 247))
        }
        val heading = TextView(this).apply {
            text = "❤️ Meri Jaan AI"
            textSize = 26f
            setTextColor(Color.rgb(160, 35, 90))
            gravity = Gravity.CENTER
        }
        chat = TextView(this).apply {
            text = "Meri Jaan AI\nNamaste! 😊 Main tumhari caring chat companion hoon.\n\nNote: Yeh pehla starter version hai. Abhi real AI model, photo analysis aur offline AI memory add nahi hui hai."
            textSize = 17f
            setTextColor(Color.DKGRAY)
            setPadding(12, 18, 12, 18)
        }
        val scroll = ScrollView(this).apply { addView(chat) }
        input = EditText(this).apply {
            hint = "Yahan message likho..."
            textSize = 16f
        }
        val send = Button(this).apply {
            text = "Send"
            setOnClickListener { sendMessage() }
        }
        val speak = Button(this).apply {
            text = "🔊 Speak last reply"
            setOnClickListener {
                val last = chat.text.toString().substringAfterLast("Meri Jaan: ", "")
                if (last.isNotBlank() && ttsReady) tts?.speak(last, TextToSpeech.QUEUE_FLUSH, null, "reply")
            }
        }
        page.addView(heading, LinearLayout.LayoutParams(-1, -2))
        page.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        page.addView(input, LinearLayout.LayoutParams(-1, -2))
        page.addView(send)
        page.addView(speak)
        setContentView(page)
    }

    private fun sendMessage() {
        val message = input.text.toString().trim()
        if (message.isEmpty()) return
        val reply = "Maine tumhara message padha: \"$message\" 😊\nYeh starter demo hai; actual AI response ke liye local AI model integration abhi baaki hai."
        chat.append("\n\nTum: $message\n\nMeri Jaan: $reply")
        input.setText("")
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale("hi", "IN"))
            ttsReady = result != TextToSpeech.LANG_MISSING_DATA &&
                    result != TextToSpeech.LANG_NOT_SUPPORTED
        }
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
