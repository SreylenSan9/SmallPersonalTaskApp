package com.example.smallpersonaltaskapp.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxColors
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smallpersonaltaskapp.ui.model.Task
import com.example.smallpersonaltaskapp.ui.theme.DarkText
import com.example.smallpersonaltaskapp.ui.theme.Purple
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone


@Composable
fun TaskItem(
    task: Task,
    onToggle: () -> Unit,
    onDelete: () -> Unit,
    onEdit:() -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .border(1.dp, Color.LightGray, RoundedCornerShape(16.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = task.isCompleted,
            onCheckedChange = {  onToggle()},
            colors = CheckboxDefaults.colors(
                checkedColor = Color.Black,
                uncheckedColor = Color.Gray,
                checkmarkColor = Color.White
            )
        )

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = task.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (task.isCompleted) Color.Gray else DarkText,
                textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None
            )

            if (task.des.isNotBlank()) {
                Text(
                    text = task.des,
                    fontSize = 15.sp,
                    color = Color.Gray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(Modifier.height(4.dp))

            Text(
                text = "${task.category.emoji} ${task.category.displayName}  •  ${task.priority.label}",
                fontSize = 14.sp,
                color = Purple
            )

            // បង្ហាញថ្ងៃ និងម៉ោង បើមាន
            val dateText = task.date?.let {
                SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).apply {
                    timeZone = TimeZone.getTimeZone("UTC")
                }.format(Date(it))
            }
            val timeText = task.time?.let {
                String.format(Locale.getDefault(), "%02d:%02d", it / 60, it % 60)
            }
            val due = listOfNotNull(dateText, timeText).joinToString("  ")
            if (due.isNotEmpty()) {
                Text(text = "⏰ $due", fontSize = 14.sp, color = Color.Gray)
            }
        }

       Column{
           IconButton(onClick = onDelete) {
               Icon(Icons.Outlined.Delete, contentDescription = "Delete", tint = Color.Red)
           }

           IconButton(onClick = {onEdit()}) {
               Icon(Icons.Outlined.Edit, contentDescription = "Delete", tint = Color.Blue)
           }
       }
    }
}