package com.pmp.radioplayerdam

import android.app.*
import android.content.Intent

import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer


class PlayerService : Service() {

    private lateinit var player: ExoPlayer

    override fun onCreate() {
        super.onCreate()
        // Crear el reproductor
        player = ExoPlayer.Builder(this).build()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val action = intent?.getStringExtra("ACTION")
        val url = intent?.getStringExtra("URL")
        Log.d("RADIO", "PLAY recibido con url: $url")

        when (action) {
            "PLAY" -> url?.let { playRadio(it) }
            "STOP" -> stopRadio()
        }

        // Iniciar en foreground con notificación
        startForeground(1, createNotification())
        return START_STICKY
    }

    private fun playRadio(url: String) {
        val mediaItem = MediaItem.fromUri(url)
        player.setMediaItem(mediaItem)
        player.prepare()
        player.play()
    }

    private fun stopRadio() {
        player.stop()
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private fun createNotification(): Notification {
        val notificationIntent = Intent(this, RadioActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this, 0, notificationIntent, PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, "radio_channel")
            .setContentTitle("Radio Player")
            .setContentText("Reproduciendo radio")
            .setSmallIcon(R.mipmap.ic_launcher) // pon un icono que tengas
            .setContentIntent(pendingIntent)
            .build()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        super.onDestroy()
        player.release()
    }
}