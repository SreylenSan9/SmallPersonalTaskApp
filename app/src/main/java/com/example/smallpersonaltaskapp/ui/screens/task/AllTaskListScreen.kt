package com.example.smallpersonaltaskapp.ui.screens.task

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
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
import com.example.smallpersonaltaskapp.ui.model.TaskCategory
import com.example.smallpersonaltaskapp.ui.theme.DarkText
import com.example.smallpersonaltaskapp.ui.theme.GrayText
import com.example.smallpersonaltaskapp.ui.theme.Purple
import com.example.smallpersonaltaskapp.ui.theme.PurpleLight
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

    //null = "All" categories
    var selectedCategory by remember { mutableStateOf<TaskCategory?>(null) }
    var selectedFilter by remember { mutableStateOf(TaskFilter.ALL) }

    // ជាន់ទី 1: filter តាម category
    val categoryTasks = if (selectedCategory == null) tasks
    else tasks.filter { it.category == selectedCategory }

    // ជាន់ទី 2: filter តាម All / Active / Completed (លើ categoryTasks)
    val filteredTasks = when(selectedFilter){
        TaskFilter.ALL -> categoryTasks
        TaskFilter.ACTIVE -> categoryTasks.filter { !it.isCompleted }
        TaskFilter.COMPLETED -> categoryTasks.filter { it.isCompleted }
    }
   // លេខរាប់លើ tab (តាម category ដែលបានជ្រើស)
    val allCount = categoryTasks.size
    val activeCount = categoryTasks.count { !it.isCompleted }
    val doneCount = categoryTasks.count { it.isCompleted }

    // Daily Focus (រាប់ task ទាំងអស់)
    val totalAll =tasks.size
    val doneAll = tasks.count{it.isCompleted}
    val progress = if (totalAll==0) 0f else doneAll/totalAll.toFloat()


    val onAddClick = {
        if (userPrefs.isLoggedIn()) navController.navigate("addTask")
        else navController.navigate("login")
    }
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(6.dp)) {

        // ---------- Daily Focus card ----------
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .border(1.dp, Color(0xFFE6E6F0), RoundedCornerShape(20.dp))
                .background(color = Purple)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
        Column(modifier = Modifier.weight(1f )) {
            Text(text = "Keep up the great pace!", fontSize = 18.sp
            , fontWeight = FontWeight.ExtraBold, color = DarkText)
            Text(text = "Steady progress across your tasks today", fontSize = 13.sp, color = Color.Gray)
            Spacer(Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatPill(text = "$doneAll Done", dot = Purple)
                StatPill(text = "${totalAll - doneAll} Pending", dot = Color(0xFFF5B301))
            }
            Spacer(Modifier.height(10.dp))
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.size(64.dp),
                    strokeWidth = 6.dp,
                    color = Purple,
                    trackColor = PurpleLight
                )
                Text(
                    text = "${(progress * 100).toInt()}%",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )
            }
        }


        }
        Spacer(Modifier.height(16.dp))

        // ---------- Category chips ----------

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)){
            item {
                CategoryChip(
                    text = "ALL",
                    selected = selectedCategory==null,
                    onClick = {selectedCategory=null}
                )
            }
            items(TaskCategory.entries){category->
                CategoryChip(text = "${category.emoji} ${category.displayName}",
                    selected = selectedCategory==category,
                    onClick = {selectedCategory=category})
            }
        }
        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFEFF1F6))
                .padding(4.dp)

        ) {
            TaskFilter.entries.forEach { filter ->
                val isSelected = filter== selectedFilter

                val count = when(filter){
                    TaskFilter.ALL -> allCount
                    TaskFilter.ACTIVE -> activeCount
                    TaskFilter.COMPLETED -> doneCount
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) Color.White else Color.Transparent)
                        .clickable() { selectedFilter = filter },
                    contentAlignment = Alignment.Center
                ){
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = filter.label,
                            fontSize = 14.sp,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                            color = if (isSelected) DarkText else Color.Gray
                        )
                        Spacer(Modifier.width(6.dp))
                        Box(modifier = Modifier
                            .clip(CircleShape)
                            .background(if (isSelected) PurpleLight else Color(0xFFE3E5EC))
                            .padding(horizontal = 7.dp, vertical = 2.dp)
                        ){
                            Text(
                                text = "$count",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Purple else Color.Gray
                            )
                        }

                    }

                }
            }
        }
        Spacer(Modifier.height(12.dp))

        // ---------- List ----------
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






@Composable
private fun CategoryChip(text: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (selected) Purple else Color.White)
            .border(
                1.dp,
                if (selected) Purple else Color(0xFFE0E0E8),
                RoundedCornerShape(20.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(
            text = text,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = if (selected) Color.White else Color.DarkGray
        )
    }
}
@Composable
private fun StatPill(text: String, dot: Color) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .border(1.dp, Color(0xFFE6E6F0), RoundedCornerShape(20.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(dot)
        )
        Spacer(Modifier.width(6.dp))
        Text(text = text, fontSize = 14.sp, color = DarkText)
    }
}