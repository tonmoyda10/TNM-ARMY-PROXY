package com.tnmarmy.proxy

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder

/**
 * VPN permission/service scaffold only.
 * IMPORTANT: This service does NOT yet create a TUN interface or forward traffic
 * to SOCKS5/HTTP. A tested tun2socks/proxy engine must be integrated before
 * advertising this app as a functioning VPN/proxy client.
 */
class ProxyVpnService : Service() {
    override fun onCreate() {
        super.onCreate()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(
                NotificationChannel(CHANNEL_ID, "TNM ARMY PROXY", NotificationManager.IMPORTANCE_LOW)
            )
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> {
                startForeground(NOTIFICATION_ID, buildNotification("VPN service scaffold started"))
            }
            ACTION_STOP -> {
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
            }
        }
        return START_NOT_STICKY
    }

    private fun buildNotification(message: String): Notification {
        val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
            Notification.Builder(this, CHANNEL_ID) else Notification.Builder(this)
        return builder.setContentTitle("TNM ARMY PROXY")
            .setContentText(message)
            .setSmallIcon(android.R.drawable.stat_sys_warning)
            .build()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    companion object {
        const val ACTION_START = "com.tnmarmy.proxy.START"
        const val ACTION_STOP = "com.tnmarmy.proxy.STOP"
        private const val CHANNEL_ID = "tnm_proxy_channel"
        private const val NOTIFICATION_ID = 101
    }
}
