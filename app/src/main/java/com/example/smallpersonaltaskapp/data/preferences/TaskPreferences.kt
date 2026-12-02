package com.example.smallpersonaltaskapp.data.preferences

import android.content.Context
import android.content.SharedPreferences
import com.example.smallpersonaltaskapp.ui.model.Task
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class TaskPreferences(context : Context){

    /*companion object គឺជា Object ដែលភ្ជាប់ជាមួយ Class មួយ ហើយអាចប្រើតាមឈ្មោះ Class បាន
    private : Variable នេះអាចប្រើបានតែនៅក្នុង Scope ដែលវាត្រូវបានកំណត់ប៉ុណ្ណោះ
    const val : តម្លៃថេរដែលត្រូវដឹងតាំងពី Compile time

    SharedPreferences រក្សាទុកបានតែ String, Int, Boolean, Long, Float។
    វាមិនអាចរក្សាទុក List<Task> បានទេ។ ដូច្នេះយើងប្រើ Gson ដើម្បីប្តូរ List ទៅជា JSON String
     ពេលរក្សាទុក ហើយប្តូរត្រឡប់មកវិញពេលអាន។
     */
    companion object {
        private const val PREF_NAME = "task_prefs"
        private const val KEY_TASKS = "tasks"
    }
    // បើកឯកសារ SharedPreferences ឈ្មោះ "task_prefs"
    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(
            PREF_NAME, Context.MODE_PRIVATE
        )
    private val gson = Gson()

     fun getTasks(): List<Task>{
        val json = prefs.getString(KEY_TASKS,null) ?: return emptyList()

        return  try {
                val type = object : TypeToken<List<Task>>(){}.type
                gson.fromJson<List<Task>>(json, type) ?: emptyList()
        }catch (e: Exception){
            emptyList()
        }
    }
    // រក្សាទុកTasksទាំងមូលជា JSON
    private fun saveTasks(tasks: List<Task>){
        prefs.edit().putString(KEY_TASKS,gson.toJson(tasks)).apply()
    }

    fun addTask(task: Task){
        saveTasks(getTasks()+task)
    }
    fun updateTask(updated: Task){
        saveTasks(getTasks().map { if (it.id == updated.id) updated else it})
    }
    fun deteleTask(id: Long){
        saveTasks(getTasks().filterNot { it.id == id })
    }
    fun toggleCompleted(id: Long){
        saveTasks(getTasks().map {
            if(it.id == id){
                it.copy(isCompleted = !it.isCompleted)
            }else{
                it
            }
        })
    }
}