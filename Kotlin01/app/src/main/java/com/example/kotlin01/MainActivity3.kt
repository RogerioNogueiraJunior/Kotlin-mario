package com.example.kotlin01

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity3 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main4)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val campo01 = findViewById<EditText>(R.id.dist)
        val campo02 = findViewById<EditText>(R.id.temp)
        val resultado = findViewById<TextView>(R.id.res)
        val botaoSoma = findViewById<Button>(R.id.button)

        // Botão para somar os valores
        botaoSoma.setOnClickListener {
            try {
                val v1 = campo01.text.toString().toDouble()
                val v2 = campo02.text.toString().toDouble()
                val total = ((v1 * v2 * v2))/2
                resultado.text = total.toString()
            } catch (e: Exception) {
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }
        }
    }
}