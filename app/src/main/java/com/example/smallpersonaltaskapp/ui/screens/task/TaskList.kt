package com.example.smallpersonaltaskapp.ui.screens.task

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment

import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class taskCategory(val label: String, val emoji: String) {
    PERSONAL("Personal", "🏠"),
    WORK("Work", "💼"),
    SHOPPING("Shopping", "🛒"),
    HEALTH("Health", "💪")
}

enum class TaskPriority(val label: String) {
    LOW("Low"),
    MEDIUM("Medium"),
    HIGH("High")
}
//@Composable
//fun TaskList(modifier: Modifier = Modifier) {
//
//    Text("Test list")
//
//}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskList(
    onBackClick: () -> Unit = {},
    onSaveTask: (
        title: String,
        notes: String,
        category: taskCategory,
        priority: TaskPriority,
        dueDateTime: String
    ) -> Unit = { _, _, _, _, _ -> }
) {
    val purplePrimary = Color(0xFF5646E8)
    val softPurpleBorder = Color(0xFFA59DF5)
    val lightPurpleBg = Color(0xFFF6F5FF)
    val lightBorder = Color(0xFFE5E7EB)
    val trackGray = Color(0xFFECEFF4)
    val textDark = Color(0xFF1F2937)
    val textMuted = Color(0xFF6B7280)
    val placeholderGray = Color(0xFF9CA3AF)

    var taskTitle by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(taskCategory.PERSONAL) }
    var selectedPriority by remember { mutableStateOf(TaskPriority.MEDIUM) }
    var dueDateTime by remember { mutableStateOf("11/26/2026 05:53 PM") }

    Scaffold(
        containerColor = Color.White,
        topBar = {
            Column {
                CenterAlignedTopAppBar(
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = Color.White
                    ),
                    navigationIcon = {
                        Surface(
                            onClick = onBackClick,
                            modifier = Modifier
                                .padding(start = 12.dp)
                                .size(40.dp),
                            shape = CircleShape,
                            color = Color.White,
                            border = BorderStroke(1.dp, lightBorder)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                                    contentDescription = "Back",
                                    tint = textDark
                                )
                            }
                        }
                    },
                    title = {
                        Text(
                            text = "New Task",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = textDark
                        )
                    },
                    actions = {
                        Button(
                            onClick = {
                                onSaveTask(
                                    taskTitle,
                                    notes,
                                    selectedCategory,
                                    selectedPriority,
                                    dueDateTime
                                )
                            },
                            modifier = Modifier.padding(end = 12.dp),
                            shape = RoundedCornerShape(14.dp),
                            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = purplePrimary,
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                text = "Save",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                )
                HorizontalDivider(thickness = 1.dp, color = Color(0xFFF3F4F6))
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // 1. Task Title (with red asterisk)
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
                    value = taskTitle,
                    onValueChange = { taskTitle = it },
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

            // 2. Notes / Description (multi-line)
            Column {
                SectionLabel(text = "Notes / Description", color = textDark)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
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

            // 3. Category (2x2 grid)
            Column {
                SectionLabel(text = "Category", color = textDark)
                Spacer(modifier = Modifier.height(10.dp))

                val rows = taskCategory.entries.chunked(2)
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    rows.forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            rowItems.forEach { category ->
                                val isSelected = category == selectedCategory
                                Surface(
                                    onClick = { selectedCategory = category },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp),
                                    shape = RoundedCornerShape(24.dp),
                                    color = if (isSelected) lightPurpleBg else Color.White,
                                    border = BorderStroke(
                                        width = if (isSelected) 1.5.dp else 1.dp,
                                        color = if (isSelected) softPurpleBorder else lightBorder
                                    )
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(horizontal = 16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(text = category.emoji, fontSize = 16.sp)
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Text(
                                            text = category.label,
                                            fontSize = 14.sp,
                                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                                            color = if (isSelected) purplePrimary else textMuted
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 4. Priority (3-option segmented control)
            Column {
                SectionLabel(text = "Priority", color = textDark)
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp)
                        .clip(RoundedCornerShape(23.dp))
                        .background(trackGray)
                        .padding(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TaskPriority.entries.forEach { priority ->
                        val isSelected = priority == selectedPriority
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxSize()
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
                                .clickable { selectedPriority = priority },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = priority.label,
                                fontSize = 14.sp,
                                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                                color = if (isSelected) textDark else textMuted
                            )
                        }
                    }
                }
            }

            // 5. Due Date & Time
            Column {
                SectionLabel(text = "Due Date & Time", color = textDark)
                Spacer(modifier = Modifier.height(8.dp))

                Surface(
                    onClick = {
                        // Hook up DatePickerDialog / TimePickerDialog here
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
                            text = dueDateTime,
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
            }

            Spacer(modifier = Modifier.height(4.dp))

            // 6. Bottom Save Task Button
            Button(
                onClick = {
                    onSaveTask(
                        taskTitle,
                        notes,
                        selectedCategory,
                        selectedPriority,
                        dueDateTime
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = purplePrimary,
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

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NewTaskScreenPreview() {
    TaskList()
}