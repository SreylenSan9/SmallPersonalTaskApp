package com.example.smallpersonaltaskapp.ui.notification

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat

class NotificationHelper(private val context: Context){

    companion object{
        const val CHANNEL_ID = "task_reminder_channel"
    }

    fun createNotificationChannel(){
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            val channel = NotificationChannel(
                CHANNEL_ID,"Task_Reminder",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            val manager = context.getSystemService(
                Context.NOTIFICATION_SERVICE
            )as NotificationManager

            manager.createNotificationChannel(channel)
        }
    }

    fun showNotification(title: String, message: String){

        // Check notification permission on Android 13+
        if(
            Build.VERSION.SDK_INT >=33 && ContextCompat.checkSelfPermission(
                context, Manifest.permission.POST_NOTIFICATIONS
            )!= PackageManager.PERMISSION_GRANTED
        ){
            return
        }

        val notification = NotificationCompat.Builder(
            context,CHANNEL_ID
        )
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()
        NotificationManagerCompat.from(context).notify(
            1001,
            notification
        )
    }
}