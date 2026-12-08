package com.example.smallpersonaltaskapp.reminder

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.smallpersonaltaskapp.MainActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone


object NotificationHelper {
    private const val CHHANNEL_ID = "task_reminders"


    // Android 8+ ត្រូវមាន channel
    private fun createChannel(context: Context){
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            val channel = NotificationChannel(
                CHHANNEL_ID,"Task Reminders", NotificationManager.IMPORTANCE_HIGH
            )
            context.getSystemService(NotificationManager::class.java)
                .createNotificationChannel(channel)
        }
    }

    fun show(context: Context,
             taskId: Long,title: String,
             des: String,
             category: String,
             priority: String,
             date: Long?,
             time: Long?)
    {

            createChannel(context)
        val openApp = PendingIntent.getActivity(
            context,
            taskId.hashCode(),
            Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            },
            PendingIntent.FLAG_MUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val dateText = date?.let {
            SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).apply {
                timeZone = TimeZone.getTimeZone("UTC")
            }.format(Date(it))
        }
        val timeText = time?.let {
            String.format(Locale.getDefault(), "%02d:%02d", it / 60, it % 60)
        }

        val due = listOfNotNull(dateText,timeText).joinToString(" ")

        // បន្ទាត់ខ្លី (បង្ហាញពេល notification បិទ)
        val shortLine = listOf(category,priority).filter { it.isNotBlank() }.joinToString("  •  ")

        // អត្ថបទវែង (បង្ហាញពេលពង្រីក notification)
        val bigText = buildString {
            if (des.isNotBlank()) appendLine(des)
            if (shortLine.isNotEmpty()) appendLine(shortLine)
            if (due.isNotEmpty()) append("⏰ $due")
        }.trim().ifEmpty { "It's time for your task" }

        val notification = NotificationCompat.Builder(context,CHHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_popup_reminder)
            .setContentTitle(title)
            .setContentTitle(shortLine.ifEmpty { "It's time for your task" })
            .setStyle(NotificationCompat.BigTextStyle().bigText(bigText))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)  // ចុចហើយបាត់
            .setContentIntent(openApp)
            .build()
        try {
            context.getSystemService(NotificationManager::class.java)
                .notify(taskId.hashCode(),notification) // បង្ហាញ
        } catch (e: SecurityException) { } // គ្មាន permission → មិន crash
    }
}