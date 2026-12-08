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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.Cloud
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.AlertDialogDefaults.shape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
import com.example.smallpersonaltaskapp.ui.theme.Purple
import com.example.smallpersonaltaskapp.ui.theme.PurpleLight
import com.example.smallpersonaltaskapp.viewmodel.TaskViewModel
import com.example.smallpersonaltaskapp.reminder.NotificationHelper
@Composable
fun HomeScreen( navController: NavController,viewModel: TaskViewModel) {

    val tasks by viewModel.task.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val userPrefs = remember { UserPreferences(context) }

    val shape = RoundedCornerShape(20.dp)

    //គណនា Progress ពី List
    val done = tasks.count { it.isCompleted }
    val total = tasks.size
    val progress = if(total==0) 0f else done/total.toFloat()

    val onAddClick = {
        if (userPrefs.isLoggedIn()) navController.navigate("addTask")
        else navController.navigate("login")
    }


    Box(modifier = Modifier.padding(horizontal = 10.dp)){
        Text(
            text = "Let's make a\nhabits together 🙌",
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold,
            color = DarkText,
            lineHeight = 34.sp
        )
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(2.dp)
            .height(180.dp)
            .clip(shape)
            .background(Purple)
            .border(
                width = 2.dp,
                color = Color(0xFFE6E6F0),
                shape = shape
            )
        ,
       // contentAlignment = Alignment.CenterStart

    ){
        Column(modifier=Modifier.padding(10.dp)) {
            Text(
                text = "Create Your Account",
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color=Color.White,
                lineHeight = 34.sp,
                modifier = Modifier.padding(horizontal = 10.dp)
            )
            Text(
                text = "Sync & backup tasks",
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold,
                color=Color.LightGray,
                lineHeight = 34.sp,
                modifier = Modifier.padding(horizontal = 10.dp)
                )

            Row(
                modifier = Modifier.padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ){

                CircleIconButton(Icons.Default.Add, "Add",)
                CircleIconButton(Icons.Outlined.Cloud, "Cloud",)
                CircleIconButton(Icons.Outlined.Lock, "Lock",)

                Column() {

                    Row( modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text("Progress", fontSize = 16.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        Text("$done/$total", fontSize = 16.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                    LinearProgressIndicator(
                        progress = {progress },                       //  filled
                        modifier = Modifier
                            .fillMaxWidth()                        // full width instead of weight
                            .height(6.dp)                          // thickness
                            .clip(CircleShape),                    // rounded ends
                        color = Color.White,                        // filled part
                        trackColor = Color.White.copy(alpha = 0.3f) // empty part
                    )
                }
            }

            }

        }

    Row {
        Text(
            text = "In Progress",
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            color = DarkText,
            lineHeight = 34.sp,
            modifier = Modifier.padding(horizontal = 10.dp)
        )
        Box(
            modifier = Modifier
                .height(30.dp)
                .width(60.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(color = PurpleLight),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "$done/$total",
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Purple,
                lineHeight = 34.sp,
                modifier = Modifier.padding(horizontal = 10.dp)
            )
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        if(tasks.isNotEmpty()){
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(tasks, key = { it.id }) { task ->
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

        }else{
            EmptyTaskState(onCreateClick = onAddClick)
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
fun CircleIconButton(icon: ImageVector,contentDescription:String,) {
    Box(modifier = Modifier
        .size(48.dp)
        .clip(CircleShape)
        .background(Color.White.copy(alpha = 0.15f))
        .border(1.dp, Color.White.copy(alpha = 0.7f), CircleShape),
        contentAlignment = Alignment.Center
    ){
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = Color.White,
            modifier = Modifier.size(22.dp)
        )
    }
}


