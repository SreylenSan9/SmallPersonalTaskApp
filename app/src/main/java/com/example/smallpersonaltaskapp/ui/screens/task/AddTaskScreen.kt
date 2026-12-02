package com.example.smallpersonaltaskapp.ui.screens.task

import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.Surface
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.smallpersonaltaskapp.ui.model.TaskPriority
import com.example.smallpersonaltaskapp.ui.model.TaskCategory
import com.example.smallpersonaltaskapp.data.preferences.TaskPreferences
import com.example.smallpersonaltaskapp.ui.model.Task
import com.example.smallpersonaltaskapp.ui.theme.DarkText
import com.example.smallpersonaltaskapp.ui.theme.Purple
import com.example.smallpersonaltaskapp.ui.theme.lightBorder
import com.example.smallpersonaltaskapp.ui.theme.lightPurpleBg
import com.example.smallpersonaltaskapp.ui.theme.placeholderGray
import com.example.smallpersonaltaskapp.ui.theme.purplePrimary
import com.example.smallpersonaltaskapp.ui.theme.softPurpleBorder
import com.example.smallpersonaltaskapp.ui.theme.textDark
import com.example.smallpersonaltaskapp.ui.theme.textMuted
import com.example.smallpersonaltaskapp.ui.theme.trackGray
import com.example.smallpersonaltaskapp.viewmodel.TaskViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import androidx.compose.material3.Switch
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun addTaskScreen(modifier: Modifier = Modifier,
                  navController: NavController,
                  viewModel: TaskViewModel
) {

//    var context = LocalContext.current
//    val taskPrefs= remember { TaskPreferences(context) }

//---------------------------------------------------------
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    var category by remember {
        mutableStateOf(TaskCategory.PERSONAL)
    }
    var priority by remember {
        mutableStateOf(TaskPriority.MEDIUM)
    }
    var date by remember { mutableStateOf<Long?>(null) }
    var time by remember { mutableStateOf<Long?>(null) }


//---------------------------------------------------------

    // use for control whether the date dialog appears.
    var showDatePicker by remember {
        mutableStateOf(false)
    }

    var showTimePicker by remember {
        mutableStateOf(false)
    }
    var reminderEnabled by remember {
        mutableStateOf(false)
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Next Task",
                            fontWeight = FontWeight.Bold,
                            color = DarkText
                        )
                    }
                },
                navigationIcon = {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .border(1.dp, Color.LightGray, CircleShape)
                            .clickable {
                                navController.popBackStack()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        },
        modifier = modifier.fillMaxSize()) {innerPadding->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Column {
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(color = textDark, fontWeight = FontWeight.SemiBold)) {
                            append("Task Title ")
                        }
                        withStyle(SpanStyle(color = Color(0xFFEF4444), fontWeight = FontWeight.Bold)) {
                            append("*")
                        }
                    },
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(24.dp),
                    placeholder = {
                        Text(
                            text = "What needs to be done?",
                            color = placeholderGray,
                            fontSize = 15.sp
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = softPurpleBorder,
                        unfocusedBorderColor = softPurpleBorder,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedTextColor = textDark,
                        unfocusedTextColor = textDark
                    )
                )
            }

            //des

            Column {
                Text(text = "Notes / Description", color = textDark,fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(115.dp),
                    shape = RoundedCornerShape(20.dp),
                    placeholder = {
                        Text(
                            text = "Add subtasks, links, or extra details...",
                            color = placeholderGray,
                            fontSize = 14.sp
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = softPurpleBorder,
                        unfocusedBorderColor = lightBorder,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedTextColor = textDark,
                        unfocusedTextColor = textDark
                    )
                )
            }

            // category
            Column {
                SectionLabel(text = "Category", color = textDark)
                Spacer(modifier = Modifier.height(10.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                     //   .border(width = 2.dp, color = Color.Red),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {


                    /*
                        chunked(2) = វាបែងចែក List ជាក្រុមៗ ដោយមួយក្រុមមាន 2 Elements
                      entries = វាជាវិធីយក Enum Constants ទាំងអស់ដែលយើងបានបង្កើតក្នុង TaskCategory
                      entries មិនមែនជាការបង្កើត Category ថ្មីទេ។ វាគ្រាន់តែយក Category ទាំងអស់ដែលមានស្រាប់។

                     */
                    TaskCategory.entries.chunked(2).forEach { rowItems->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                //.border(width = 1.dp, color = Color.Blue)
                                .padding(horizontal = 1.dp)

                            ,
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            rowItems.forEach { item->
                                val isSelected = category == item
                                FilterChip(
                                    selected = category == item,
                                    onClick = {
                                        category=item
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp),
                                    shape = RoundedCornerShape(24.dp),
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = lightPurpleBg,
                                        containerColor = Color.White,
                                        selectedLabelColor = Purple,
                                        labelColor = Color.DarkGray
                                    ),
                                    border = BorderStroke(
                                        width = if (isSelected) 1.5.dp else 1.dp,
                                        color = if (isSelected) softPurpleBorder else lightBorder
                                    ),

                                    label = {
                                       // Text("${item.emoji} ${item.displayName}")
                                        Text(text = item.emoji, fontSize = 16.sp)
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Text(
                                            text = item.displayName,
                                            fontSize = 14.sp,
                                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                                            color = if (isSelected) purplePrimary else textMuted
                                        )

                                    }
                                )
                            }
                        }
                    }

                }
            }

            //Priority

            Column{

                SectionLabel(text = "Priority", color = textDark)
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .clip(RoundedCornerShape(23.dp))
                        .background(trackGray)
                        .padding(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TaskPriority.entries.forEach { pro ->
                        val isSelected = priority == pro
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp)
                                .width(20.dp)
                                .then(
                                    if (isSelected) {
                                        Modifier
                                            .shadow(2.dp, RoundedCornerShape(20.dp))
                                            .background(Color.White, RoundedCornerShape(20.dp))
                                    } else {
                                        Modifier
                                    }
                                )
                                .clip(RoundedCornerShape(20.dp))
                                .clickable { priority = pro },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = pro.label,
                                fontSize = 14.sp,
                                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                                color = if (isSelected) textDark else textMuted
                            )
                        }
                    }
                }
            }

            //Date
            Surface(
                onClick = {
                    showDatePicker = true
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(26.dp),
                color = Color.White,
                border = BorderStroke(1.dp, lightBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
//                        text = if (date == null) {
//                            "Select Due Date"
//                        } else {
//                            SimpleDateFormat(
//                                "dd MMM yyyy",
//                                Locale.getDefault()
//                            ).format(Date(date!!))
//                        },
                        text = date?.let{ SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).apply {
                            timeZone= TimeZone.getTimeZone("UTC")
                        }.format(Date(it))
                        } ?: "Select Due Date",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = textDark
                    )

                    Icon(
                        imageVector = Icons.Outlined.CalendarToday,
                        contentDescription = "Select Due Date",
                        tint = textMuted,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            //Time
            Surface(
                onClick = {
                    showTimePicker = true
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(26.dp),
                color = Color.White,
                border = BorderStroke(1.dp, lightBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
//                        text = if (time == null) {
//                            "Select Due Time"
//                        } else {
//                            val hour = (time!! / 60).toInt()
//                            val minute = (time!! % 60).toInt()
//
//                            String.format(
//                                Locale.getDefault(),
//                                "%02d:%02d",
//                                hour,
//                                minute
//                            )
//                        },
                        text = time?.let {
                            String.format(Locale.getDefault(), "%02d:%02d", it / 60, it % 60)
                        } ?: "Select Due Time",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = textDark
                    )

                    Icon(
                        imageVector = Icons.Outlined.AccessTime,
                        contentDescription = "Select Due Time",
                        tint = textMuted,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            if (showDatePicker) {
                val datePickerState = rememberDatePickerState(initialSelectedDateMillis = date)
                DatePickerDialog(
                    onDismissRequest = { showDatePicker = false },
                    confirmButton = {
                        TextButton(onClick = {
                            date = datePickerState.selectedDateMillis
                            showDatePicker = false
                        }) { Text("OK") }
                    },
                    dismissButton = {
                        TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
                    }
                ) {
                    DatePicker(state = datePickerState)
                }
            }

            if (showTimePicker) {
                val timePickerState = rememberTimePickerState(
                    initialHour = time?.div(60)?.toInt() ?: 9,
                    initialMinute = time?.rem(60)?.toInt() ?: 0,
                    is24Hour = true
                )
                AlertDialog(
                    onDismissRequest = { showTimePicker = false },
                    confirmButton = {
                        TextButton(onClick = {
                            time = timePickerState.hour * 60L +
                                    timePickerState.minute
                            showTimePicker = false
                        }) { Text("OK") }
                    },
                    dismissButton = {
                        TextButton(onClick = { showTimePicker = false }) { Text("Cancel") }
                    },
                    text = { TimePicker(state = timePickerState) }
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Remind me",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = textDark
                )
                Switch(
                    checked = reminderEnabled,
                    onCheckedChange = { reminderEnabled = it },
                    enabled = date != null && time != null
                )
            }

            Button(
                onClick = {
                    if(title.isNotBlank()){
                       viewModel.addTask(
                           Task(
                               id = System.currentTimeMillis(),
                               title=title.trim(),
                               des = description.trim(),
                               category=category,
                               date=date,
                               time = time,
                               priority = priority,
                               reminderEnabled = reminderEnabled
                           )
                       )
                        navController.popBackStack()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Purple,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Save Task",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun SectionLabel(text: String, color: Color) {
    Text(
        text = text,
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
        color = color
    )
}