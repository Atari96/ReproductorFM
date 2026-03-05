package com.pmp.radioplayerdam


import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class RadioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_radio)

        // Crear canal de notificación
        createNotificationChannel(this)

        val btnPlay = findViewById<Button>(R.id.btnPlay)
        val btnStop = findViewById<Button>(R.id.btnStop)

        btnPlay.setOnClickListener {
            val intent = Intent(this, PlayerService::class.java)
            intent.putExtra("ACTION", "PLAY")
            intent.putExtra("URL", "https://playerservices.streamtheworld.com/api/livestream-redirect/CADENASER.mp3")
            startService(intent)
        }

        btnStop.setOnClickListener {
            val intent = Intent(this, PlayerService::class.java)
            intent.putExtra("ACTION", "STOP")
            startService(intent)
        }
    }

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "radio_channel",
                "Radio Player Channel",
                NotificationManager.IMPORTANCE_LOW
            )
            val manager = context.getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
}