package com.example.smallpersonaltaskapp.data.repository

import com.example.smallpersonaltaskapp.data.preferences.TaskPreferences
import com.example.smallpersonaltaskapp.ui.model.Task


/*
taskPreference គឺជា Object ដែល Repository ត្រូវការប្រើ
TaskPreference គឺជា Class ដែលយើងបង្កើតសម្រាប់រក្សាទុក និងអាន Task ពី SharedPreferences

val preference = TaskPreference(context)
val repository = TaskRepository(preference)
យើងបង្កើត TaskPreference មុន រួចយកវាទៅផ្ដល់ឱ្យ TaskRepository
=>នេះហៅថា Dependency Injection (DI) គឺការផ្ដល់ Object ដែល Class មួយត្រូវការពីខាងក្រៅ
 */
class TaskRepository(private val taskPreferences: TaskPreferences) {

    fun getTasks(): List<Task> = taskPreferences.getTasks()

    fun addTask(task: Task) = taskPreferences.addTask(task)

    fun updatedTask(task: Task) = taskPreferences.updateTask(task)

    fun deleteTask(id: Long)= taskPreferences.deteleTask(id)

    fun toggleCompleted(id: Long) = taskPreferences.toggleCompleted(id)

}