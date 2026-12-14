package com.example.smallpersonaltaskapp.ui.screens.task

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.smallpersonaltaskapp.ui.model.TaskCategory
import com.example.smallpersonaltaskapp.ui.theme.DarkText
import com.example.smallpersonaltaskapp.ui.theme.Purple
import com.example.smallpersonaltaskapp.viewmodel.TaskViewModel

@Composable
fun AnalysisTaskScreen(viewModel: TaskViewModel) {

    //ប្រមូលទិន្នន័យពី StateFlow ហើយបម្លែងវាទៅជា Compose State ដើម្បីឱ្យ UI អាចប្រើប្រាស់បាន
    val tasks by viewModel.task.collectAsStateWithLifecycle()

    val total = tasks.size
    val done = tasks.count{it.isCompleted}
    val rate = if(total==0) 0 else (done * 100 )/total

    Column(modifier = Modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(10.dp)

    ) {
        Text(
            text = "PRODUCTIVITY INSIGHTS",
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = Purple
        )
        Text(
            text = "Analytics",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = DarkText
        )
        Spacer(Modifier.height(16.dp))

        // ---------- 3 stat cards ----------
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard("$total", "Total", DarkText, Modifier.weight(1f))
            StatCard("$done", "Done", Purple, Modifier.weight(1f))
            StatCard("$rate%", "Rate", Color(0xFF16A34A), Modifier.weight(1f))
        }
        Spacer(Modifier.height(16.dp))


        // ---------- Breakdown by category ----------
        Column(modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .border(1.dp,  Color(0xFFE6E6F0),RoundedCornerShape(20.dp))
            .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)

        ) {
            Text(
                text = "Breakdown by Category",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )
            TaskCategory.entries.forEach { category ->
                val inCategory = tasks.filter { it.category==category }
                val categoryDone = inCategory.count{it.isCompleted}
                val categoryTotal = inCategory.size
                val fraction = if (categoryTotal==0) 0f else categoryDone/categoryTotal.toFloat()
                Column {
                    Row(modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween)
                    {
                        Text(
                            text = "${category.emoji} ${category.displayName}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = DarkText
                        )
                        Text(
                            text = "$categoryDone/$categoryTotal",
                            fontSize = 13.sp,
                            color = Color.Gray
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    // track + filled bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFEFF1F6))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(fraction)
                                .height(8.dp)
                                .clip(CircleShape)
                                .background(Purple)
                        )
                    }
                }
            }
        }
    }

}

@Composable
fun StatCard(value: String, label: String, valueColor: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .border(1.dp, Color(0xFFE6E6F0), RoundedCornerShape(20.dp))
            .background(Color.White)
            .padding(vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            color = valueColor
        )
        Text(text = label, fontSize = 12.sp, color = Color.Gray)
    }
}