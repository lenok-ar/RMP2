package com.example.attributes

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var editText: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        editText = findViewById(R.id.editText)

        initButtons()
    }

    private fun initButtons() {

        val button_blackText: Button = findViewById(R.id.button_blackText)
        button_blackText.setOnClickListener {
            editText.setTextColor(Color.BLACK)
        }

        val button_redText: Button = findViewById(R.id.button_redText)
        button_redText.setOnClickListener {
            editText.setTextColor(Color.RED)
        }

        val button_size8: Button = findViewById(R.id.button_size8)
        button_size8.setOnClickListener {
            editText.textSize = 8f
        }

        val button_size24: Button = findViewById(R.id.button_size24)
        button_size24.setOnClickListener {
            editText.textSize = 24f
        }

        val button_whiteColor: Button = findViewById(R.id.button_whiteColor)
        button_whiteColor.setOnClickListener {
            editText.setBackgroundColor(Color.WHITE)
        }

        val button_yellowColor: Button = findViewById(R.id.button_yellowColor)
        button_yellowColor.setOnClickListener {
            editText.setBackgroundColor(Color.YELLOW)
        }
    }
}