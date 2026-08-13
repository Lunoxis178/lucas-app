package com.lucas.app

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val resultText = findViewById<TextView>(R.id.resultText)
        val talkButton = findViewById<Button>(R.id.talkButton)

        talkButton.setOnClickListener {
            resultText.text = "Button tapped! Voice comes next."
        }
    }
}