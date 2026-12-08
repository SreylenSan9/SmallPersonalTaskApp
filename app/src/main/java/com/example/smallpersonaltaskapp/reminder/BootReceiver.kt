package com.example.smallpersonaltaskapp.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.smallpersonaltaskapp.data.preferences.TaskPreferences

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            TaskPreferences(context).getTasks().forEach {
                ReminderScheduler.schedule(context, it)
            }
        }
    }
}