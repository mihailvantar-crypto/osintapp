package com.example.osintapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.URL

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
        }

        val input = EditText(this).apply { hint = "+8613800138000" }
        val button = Button(this).apply { text = "Искать" }
        val output = TextView(this).apply {
            text = "Результат:"
            setTextIsSelectable(true)
        }

        layout.addView(input)
        layout.addView(button)
        layout.addView(output)
        setContentView(layout)

        button.setOnClickListener {
            val phone = input.text.toString().trim()
            if (phone.isEmpty()) {
                output.text = "Введите номер"
                return@setOnClickListener
            }
            output.text = "Запрос..."
            lifecycleScope.launch {
                val result = withContext(Dispatchers.IO) {
                    try {
                        val url = "https://ваш-backend.com/lookup/$phone"
                        URL(url).readText()
                    } catch (e: Exception) {
                        "Ошибка: ${e.message}"
                    }
                }
                output.text = result
            }
        }
    }
}
