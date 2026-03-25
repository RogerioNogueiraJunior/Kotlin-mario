package com.example.kotlin01

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity6 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main7)

        var btnex1 = findViewById<Button>(R.id.btnex1)
        var btnex2 = findViewById<Button>(R.id.btnex2)
        var btnex3 = findViewById<Button>(R.id.btnex3)
        var btnex4 = findViewById<Button>(R.id.btnex4)
        var btnex5 = findViewById<Button>(R.id.btnex5)
        var btnex6 = findViewById<Button>(R.id.btnex6)
        var btnex = findViewById<Button>(R.id.btnex)

        btnex.setOnClickListener {
            var in5 = Intent(this, MainActivity3::class.java)
            startActivity(in5)
        }

        btnex6.setOnClickListener {
            var in6 = Intent(this, MainActivity8::class.java)
            startActivity(in6)
        }

        btnex5.setOnClickListener {
            var in6 = Intent(this, MainActivity7::class.java)
            startActivity(in6)
        }

        btnex4.setOnClickListener {
            var in4 = Intent(this, MainActivity5::class.java)
            startActivity(in4)
        }


        btnex3.setOnClickListener {
            var in3 = Intent(this, MainActivity4::class.java)
            startActivity(in3)
        }

        btnex1.setOnClickListener {
            var in1 = Intent(this, MainActivity::class.java)
            startActivity(in1)
        }

        btnex2.setOnClickListener {
            var in2 = Intent(this, MainActivity2::class.java)
            startActivity(in2)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}