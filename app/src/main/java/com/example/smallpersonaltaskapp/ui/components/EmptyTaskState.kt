package com.example.smallpersonaltaskapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smallpersonaltaskapp.data.preferences.UserPreferences
import com.example.smallpersonaltaskapp.ui.theme.DarkText
import com.example.smallpersonaltaskapp.ui.theme.Purple
import com.example.smallpersonaltaskapp.ui.theme.PurpleLight

@Composable
fun EmptyTaskState(onCreateClick: () -> Unit) {

    Box(modifier= Modifier
        .fillMaxWidth()
        .height(350.dp)
        .padding(10.dp)
        .clip(RoundedCornerShape(12.dp))
        //  .background(color = PurpleLight)
        .border(1.dp, Color.LightGray, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ){
        Column(modifier = Modifier.fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(modifier = Modifier
                .padding(horizontal = 80.dp)
                .size(55.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(color = PurpleLight)
                .border(1.dp, Color.White.copy(alpha = 0.7f), RoundedCornerShape(12.dp)),
                // .padding(horizontal = 50.dp),
                contentAlignment = Alignment.Center

            ){
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "add",
                    tint = Purple,
                    modifier = Modifier.size(30.dp)
                )
            }
            Text(
                text = "No task or habits yet",
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = DarkText,
                lineHeight = 34.sp,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
            Text(
                text = "You are in Guest Mode. Create your first \n" +
                        "habit locally or sign up anytime to sync.\n",
                fontSize = 14.sp,
                fontWeight = FontWeight(weight = 400),
                color = DarkText,
                lineHeight = 34.sp
            )
            Box(modifier = Modifier .padding(horizontal = 30.dp)
                .height(50.dp)
                .width(200.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(color = PurpleLight)
                .border(1.dp, Color.White.copy(alpha = 0.7f), RoundedCornerShape(12.dp))
                .clickable{
                    onCreateClick()
                }
                ,
                // .padding(horizontal = 50.dp),
                contentAlignment = Alignment.Center

            ){
                Row {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "add",
                        tint = Purple,
                        modifier = Modifier.size(30.dp)
                    )
                    Spacer(Modifier.height(20.dp).width(10.dp))
                    Text(text="Create Frist Habit",   fontWeight = FontWeight(weight = 600),)
                }
            }
        }
    }
    
}