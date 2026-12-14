package com.example.smallpersonaltaskapp.ui.screens.auth

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.smallpersonaltaskapp.data.preferences.UserPreferences

@Composable
fun UserProfile(navController: NavController) {

    val context = LocalContext.current
    val userPrefs = remember { UserPreferences(context) }
    val backStackEntry by navController.currentBackStackEntryAsState()

    val userProfile = remember(backStackEntry) {
        val fullName = userPrefs.getUser()?.fullName.orEmpty()
        if (userPrefs.isLoggedIn() && fullName.isNotBlank()) fullName else "Guest"
    }

    Text("Profile")
    Text("Hello $userProfile", style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 24.sp))

}