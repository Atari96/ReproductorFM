package com.pmp.radioplayerdam

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnRadio = findViewById<Button>(R.id.btnRadio)
        val btnMusica = findViewById<Button>(R.id.btnMusica)
        btnRadio.setOnClickListener {
            val intent = Intent(this, RadioActivity::class.java)
            startActivity(intent)
        }

        btnMusica.setOnClickListener {
            Toast.makeText(this, "Próximamente", Toast.LENGTH_SHORT).show()
        }
    }
}