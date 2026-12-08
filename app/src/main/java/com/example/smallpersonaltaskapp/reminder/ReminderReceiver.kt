package com.example.smallpersonaltaskapp.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log




class ReminderReceiver : BroadcastReceiver() {



    // ត្រូវបានហៅដោយស្វ័យប្រវត្តិពេល alarm ដល់ម៉ោង
    override fun onReceive(context: Context, intent: Intent) {
        Log.d("REMINDER", "Receiver fired")

        val id = intent.getLongExtra("task_id", -1L)
        val title = intent.getStringExtra("task_title") ?: "Task reminder"
        val des = intent.getStringExtra("task_des") ?: ""
        val category = intent.getStringExtra("task_category") ?: ""
        val priority = intent.getStringExtra("task_priority") ?: ""
        val date = intent.getLongExtra("task_date", -1L).takeIf { it != -1L }
        val time = intent.getLongExtra("task_time", -1L).takeIf { it != -1L }

        NotificationHelper.show(context, id, title, des, category, priority, date, time)
    }
}