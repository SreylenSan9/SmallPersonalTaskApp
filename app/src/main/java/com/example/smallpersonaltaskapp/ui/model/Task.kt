package com.example.smallpersonaltaskapp.ui.model


data class Task(
    val id : Long,
    val title: String,
    val des : String = "",
    val category : TaskCategory,
    val date: Long? = null,
    val time:Long? = null,
    val priority: TaskPriority,
    val isCompleted: Boolean =false,
    val reminderEnabled: Boolean=false
)
