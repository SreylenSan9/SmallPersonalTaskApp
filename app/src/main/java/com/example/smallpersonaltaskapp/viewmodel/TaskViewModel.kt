    package com.example.smallpersonaltaskapp.viewmodel

    import android.app.Application
    import androidx.lifecycle.AndroidViewModel
    import com.example.smallpersonaltaskapp.data.preferences.TaskPreferences
    import com.example.smallpersonaltaskapp.data.repository.TaskRepository
    import com.example.smallpersonaltaskapp.reminder.ReminderScheduler
    import com.example.smallpersonaltaskapp.ui.model.Task
    import kotlinx.coroutines.flow.MutableStateFlow
    import kotlinx.coroutines.flow.StateFlow
    import kotlinx.coroutines.flow.asStateFlow

    class TaskViewModel(application: Application): AndroidViewModel(application) {

        private val repository = TaskRepository(TaskPreferences(application))

        //MutableStateFlow គឺដូចជាប្រអប់មួយដែលផ្ទុកទិន្នន័យ។ នៅពេលទិន្នន័យក្នុងប្រអប់ផ្លាស់ប្ដូរ វានឹងជូនដំណឹងទៅអ្នកដែលកំពុងប្រើវា
        //MutableStateFlow ប្រើសម្រាប់គ្រប់គ្រង State និងជូនដំណឹងទៅ UI នៅពេលទិន្នន័យផ្លាស់ប្ដូរ

        private val tasks = MutableStateFlow<List<Task>>(emptyList())

        // UI អានបានតែប៉ុណ្ណោះ
        val task: StateFlow<List<Task>> = tasks.asStateFlow()

        init {
            loadTasks() // អានពី SharedPreferences ដាក់ចូល StateFlow
        }

        private fun loadTasks(){
            tasks.value = repository.getTasks()
        }

        fun addTask(task: Task){
            repository.addTask(task)
            ReminderScheduler.schedule(getApplication(), task)
            loadTasks()
        }

        //it គឺជា Implicit Parameter របស់ Lambda តំណាងឱ្យ Object មួយដែល Function កំពុងយកមកពិនិត្យ
        fun getById(id: Long): Task? = tasks.value.find { it.id==id }

        fun updateTask(task: Task){
            repository.updatedTask(task)
            ReminderScheduler.schedule(getApplication(), task)
            loadTasks()
        }

        fun deleteTask(id:Long){
            repository.deleteTask(id)
            ReminderScheduler.cancel(getApplication(), id)
            loadTasks()
        }

        fun toggleCompleted(id: Long) {
            repository.toggleCompleted(id)
            repository.getTasks().find { it.id == id }?.let {
                ReminderScheduler.schedule(getApplication(), it)
            }
            loadTasks()
        }
    }