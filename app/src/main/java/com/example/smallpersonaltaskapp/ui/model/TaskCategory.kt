package com.example.smallpersonaltaskapp.ui.model

enum class TaskCategory(
    val displayName: String,
    val emoji:String
) {
    PERSONAL("Personal", "🏠"),
    WORK("Work", "💼"),
    SHOPPING("Shopping", "🛒"),
    HEALTH("Health", "💪")
}