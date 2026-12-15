package com.example.smallpersonaltaskapp.ui.screens.auth

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.smallpersonaltaskapp.data.preferences.UserPreferences
import java.io.File
import androidx.compose.runtime.setValue


private fun compyImageToInternal(context: Context,uri: Uri): String? = try {

    val file = File(context.filesDir,"Profile_${System.currentTimeMillis()}.jpg")
    context.contentResolver.openInputStream(uri)?.use { input->
        file.outputStream().use { output-> input.copyTo(output) }
    }
    Uri.fromFile(file).toString()
}catch (e: Exception){
    null
}

@Composable
fun EditProfileScreen(modifier: Modifier = Modifier) {

    val context = LocalContext.current
    val userPrefs = remember { UserPreferences(context) }
    val user = remember { userPrefs.getUser() }

    var fullName by remember { mutableStateOf(user?.fullName.orEmpty()) }
    var email by remember {mutableStateOf(user?.email.orEmpty()) }
    var imageUri by remember { mutableStateOf(user?.profileImageUri) }
    var imageUrlText by remember { mutableStateOf("") }


    val picker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) {uri ->
        if (uri != null){
            compyImageToInternal(context,uri)?.let { imageUri=it }
        }
    }

    val canSave = fullName.isNotBlank()&& email.contains("@")

    Column() { }

    
}

