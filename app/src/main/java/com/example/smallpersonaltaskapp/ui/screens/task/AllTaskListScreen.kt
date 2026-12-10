package com.example.smallpersonaltaskapp.ui.screens.task

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.smallpersonaltaskapp.data.preferences.UserPreferences
import com.example.smallpersonaltaskapp.ui.components.EmptyTaskState
import com.example.smallpersonaltaskapp.ui.components.TaskItem
import com.example.smallpersonaltaskapp.ui.theme.DarkText
import com.example.smallpersonaltaskapp.viewmodel.TaskViewModel

enum class TaskFilter(val label: String) {
    ALL("All"),
    ACTIVE("Active"),
    COMPLETED("Completed")
}
@Composable
fun AllTaskListScreen( navController: NavController,
                       viewModel: TaskViewModel,
                      ) {




    val tasks by viewModel.task.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val userPrefs = remember { UserPreferences(context) }


    var selectedFilter by remember { mutableStateOf(TaskFilter.ALL) }

    val filteredTasks = when(selectedFilter){
        TaskFilter.ALL -> tasks
        TaskFilter.ACTIVE -> tasks.filter { !it.isCompleted }
        TaskFilter.COMPLETED -> tasks.filter { it.isCompleted }
    }

    val onAddClick = {
        if (userPrefs.isLoggedIn()) navController.navigate("addTask")
        else navController.navigate("login")
    }
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFEFF1F6))
                .padding(4.dp)

        ) {
            TaskFilter.entries.forEach { filter ->
                val isSelected = filter== selectedFilter
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) Color.White else Color.Transparent)
                        .clickable() { selectedFilter = filter },
                    contentAlignment = Alignment.Center
                ){

                    Text(text = filter.label,
                        fontSize = 14.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        color = if (isSelected) DarkText else Color.Gray
                        )
                }
            }
        }
        Spacer(Modifier.height(12.dp))



        if(tasks.isEmpty()){
            EmptyTaskState(onCreateClick = onAddClick)

        }else if (filteredTasks.isEmpty()){
            Text(
                text = when(selectedFilter){
                    TaskFilter.ACTIVE -> "No active tasks 🎉"
                    TaskFilter.COMPLETED ->  "No completed tasks yet"
                    else -> ""
                },
                color = Color.Gray
            )
        }else{
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(filteredTasks, key = { it.id }) { task ->
                    TaskItem(
                        task = task,
                        onToggle = {

                            viewModel.toggleCompleted(id = task.id)
                        },
                        onEdit = {navController.navigate("editTask/${task.id}")},
                        onDelete = { viewModel.deleteTask(task.id) },

                        )
                }
            }
        }

//        Button(onClick = {
//            NotificationHelper.show(
//                context, 1L, "Test task", "Hello reminder",
//                "🛒 Shopping", "High", null, null
//            )
//        }) { Text("Test notification") }
    }
}