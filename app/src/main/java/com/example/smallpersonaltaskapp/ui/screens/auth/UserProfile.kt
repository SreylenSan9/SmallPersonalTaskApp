package com.example.smallpersonaltaskapp.ui.screens.auth

import androidx.annotation.ContentView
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import coil.compose.AsyncImage
import com.example.smallpersonaltaskapp.data.preferences.UserPreferences
import com.example.smallpersonaltaskapp.ui.theme.DarkText
import com.example.smallpersonaltaskapp.ui.theme.Purple
import com.example.smallpersonaltaskapp.ui.theme.PurpleLight
import com.example.smallpersonaltaskapp.viewmodel.TaskViewModel

@Composable
fun UserProfile(navController: NavController,viewModel: TaskViewModel) {

    val context = LocalContext.current
    val userPrefs = remember { UserPreferences(context) }

    //យកទិន្នន័យពី StateFlow របស់ ViewModel មកបម្លែងជា State ដែល Jetpack Compose អាចស្គាល់ និងប្រើប្រាស់បាន
    val tasks by viewModel.task.collectAsStateWithLifecycle()

    // read again each time we come back from the edit screen
    val backStackEntry by navController.currentBackStackEntryAsState()
    val user = remember(backStackEntry) {userPrefs.getUser()  }

    val done = tasks.count{it.isCompleted}
    val rate = if (tasks.isEmpty()) 0 else done * 100 / tasks.size




//     val userProfile = remember(backStackEntry) {
//        val fullName = userPrefs.getUser()?.fullName.orEmpty()
//        if (userPrefs.isLoggedIn() && fullName.isNotBlank()) fullName else "Guest"
//    }
//
//    Text("Profile")
//    Text("Hello $userProfile", style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 24.sp))

    Column(modifier = Modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .border(1.dp, Color(0xFFE6E6F0), RoundedCornerShape(24.dp))
                .background(Color.White)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Avatar(name = user?.fullName.orEmpty(), imageUri = user?.profileImageUri, size = 96)
            Spacer(Modifier.height(10.dp))

            Text(
                user?.fullName.orEmpty().ifBlank { "Guest" },
                fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = DarkText
            )

            Text(user?.email.orEmpty(), fontSize = 13.sp, color = Color.Gray)
            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ProfileStat("$done", "Tasks Done")
                ProfileStat("$rate%", "Completion")
            }

        }
        Spacer(Modifier.height(20.dp))
        MenuRow("Edit Profile", "Name, photo & email") { navController.navigate("editProfile") }
        Spacer(Modifier.height(16.dp))

        //Log out
        Box(modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFFFEFEF))
            .clickable{
                userPrefs.logout()
                navController.navigate("login"){
                    popUpTo(0){inclusive=true}
                }
            },
            contentAlignment = Alignment.Center
        ) {
            Text("Log Out", color = Color.Red, fontWeight = FontWeight.Bold)
        }


    }



}

@Composable
fun Avatar(name: String, imageUri: String?, size: Int) {
    Box(
        modifier = Modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(Purple),
        contentAlignment = Alignment.Center
    ) {
        if (!imageUri.isNullOrBlank()) {
            AsyncImage(
                model = imageUri,                       // works for URL and file path
                contentDescription = "Profile photo",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            val initials = name.trim().split(" ").filter { it.isNotBlank() }
                .take(2).joinToString("") { it.first().uppercase() }
            Text(
                initials.ifEmpty { "?" }, color = Color.White,
                fontSize = (size / 3).sp, fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ProfileStat(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = DarkText)
        Text(label, fontSize = 12.sp, color = Color.Gray)
    }
}

@Composable
private fun MenuRow(title: String, subtitle: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .border(1.dp, Color(0xFFE6E6F0), RoundedCornerShape(20.dp))
            .background(Color.White)
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(36.dp).clip(CircleShape).background(PurpleLight),
            contentAlignment = Alignment.Center
        ) { Text("👤") }
        Spacer(Modifier.padding(6.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.SemiBold, color = DarkText)
            Text(subtitle, fontSize = 12.sp, color = Color.Gray)
        }
        Text(">", color = Color.Gray)
    }
}