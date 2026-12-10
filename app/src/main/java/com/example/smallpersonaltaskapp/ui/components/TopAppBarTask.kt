package com.example.smallpersonaltaskapp.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.smallpersonaltaskapp.data.preferences.UserPreferences
import com.example.smallpersonaltaskapp.ui.theme.DarkText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarTask(selectedScreen: Int,navController: NavController) {

    val context = LocalContext.current
    val userPrefs = remember { UserPreferences(context) }
    when(selectedScreen){

       0->{
            TopAppBar(
                navigationIcon ={
                    Box(modifier = Modifier
                        .padding(horizontal = 12.dp)
                        .size(44.dp)
                        .border(1.dp, Color(0xFFE6E6F0), shape = RoundedCornerShape(14.dp))
                        .clip(RoundedCornerShape(14.dp))
                        .clickable {},
                        contentAlignment = Alignment.Center


                    ){
                        Icon(imageVector = Icons.Default.Apps, contentDescription = "home")

                    }
                },
                title = {
                    Text("Friday, 27", fontWeight = FontWeight.Bold, color = DarkText)
                },
                actions = {
                    Box(modifier = Modifier
                        .padding(horizontal = 12.dp)
                        .size(44.dp)
                        .border(1.dp, Color(0xFFE6E6F0), shape = RoundedCornerShape(14.dp))
                        .clip(RoundedCornerShape(14.dp))
                        .clickable {},
                        contentAlignment = Alignment.Center

                    ){
                        Icon(imageVector = Icons.Default.Notifications, contentDescription = "home")

                    }
                }

            )

        }
        1->{
            TopAppBar(
                navigationIcon ={
                  Box(
                      modifier = Modifier
                          .padding(horizontal = 20.dp),
                       contentAlignment = Alignment.Center

                  ){
                      Text("Hello Alex", style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 24.sp))
                  }

                },
                title = {
                    Text("Friday, 27", fontWeight = FontWeight.Bold, color = DarkText)
                },
                actions = {
                    Box(modifier = Modifier
                        .padding(horizontal = 12.dp)
                        .size(44.dp)
                        .border(1.dp, Color(0xFFE6E6F0), shape = RoundedCornerShape(14.dp))
                        .clip(RoundedCornerShape(14.dp))
                        .clickable {},
                        contentAlignment = Alignment.Center

                    ){
                        Icon(imageVector = Icons.Default.Settings, contentDescription = "home")

                    }
                }

            )


        }
    }
}

