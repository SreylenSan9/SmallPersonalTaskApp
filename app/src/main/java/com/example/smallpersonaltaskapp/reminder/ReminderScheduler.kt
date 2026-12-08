package com.example.smallpersonaltaskapp.reminder

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.example.smallpersonaltaskapp.ui.model.Task
import android.app.AlarmManager
import android.os.Build
import java.util.Calendar
import java.util.TimeZone
object ReminderScheduler {

    private fun pendingIntent(context: Context, task: Task?, taskId: Long): PendingIntent {
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            task?.let {
                putExtra("task_id", it.id)
                putExtra("task_title", it.title)
                putExtra("task_des", it.des)
                putExtra("task_category", "${it.category.emoji} ${it.category.displayName}")
                putExtra("task_priority", it.priority.label)
                putExtra("task_date", it.date ?: -1L)   // -1 = គ្មានថ្ងៃ
                putExtra("task_time", it.time ?: -1L)   // -1 = គ្មានម៉ោង
            }
        }
        return PendingIntent.getBroadcast(
            context,
            taskId.hashCode(),
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
    }

    // date = UTC millis (ពី DatePicker), time = នាទីក្នុងមួយថ្ងៃ (ម៉ោងក្នុងស្រុក)
    private fun triggerMillis(date: Long, time: Long): Long {
        val utc = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
            .apply { timeInMillis = date }

        return Calendar.getInstance().apply {
            clear()
            set(
                utc.get(Calendar.YEAR),
                utc.get(Calendar.MONTH),
                utc.get(Calendar.DAY_OF_MONTH),
                (time / 60).toInt(),   // ម៉ោង
                (time % 60).toInt(),   // នាទី
                0
            )
        }.timeInMillis
    }

    fun schedule(context: Context, task: Task) {
        cancel(context, task.id)                          // លុប alarm ចាស់មុន

        if (!task.reminderEnabled || task.isCompleted) return
        val date = task.date ?: return
        val time = task.time ?: return

        val triggerAt = triggerMillis(date, time)
        if (triggerAt <= System.currentTimeMillis()) return   // ម៉ោងកន្លងហើយ

        android.util.Log.d("REMINDER", "Scheduled at $triggerAt, now ${System.currentTimeMillis()}")
        val alarmManager = context.getSystemService(AlarmManager::class.java)
        val pi = pendingIntent(context, task, task.id)

        val canExact = Build.VERSION.SDK_INT < Build.VERSION_CODES.S ||
                alarmManager.canScheduleExactAlarms()

        if (canExact) {
            alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt, pi)
        } else {
            alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt, pi)
        }
    }

    fun cancel(context: Context, taskId: Long) {
        val alarmManager = context.getSystemService(AlarmManager::class.java)
        alarmManager.cancel(pendingIntent(context, null, taskId))
    }
}