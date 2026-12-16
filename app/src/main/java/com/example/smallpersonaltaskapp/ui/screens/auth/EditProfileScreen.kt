package com.example.smallpersonaltaskapp.ui.screens.auth

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.smallpersonaltaskapp.data.preferences.UserPreferences
import java.io.File
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.smallpersonaltaskapp.ui.theme.DarkText
import com.example.smallpersonaltaskapp.ui.theme.Purple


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
fun EditProfileScreen(navController: NavController) {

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

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)


    ) {
        Text("Edit profile ", fontSize = 26.sp,fontWeight = FontWeight.ExtraBold,
            color = DarkText,modifier = Modifier.fillMaxWidth()
        )

        /*picker	ឧបករណ៍បើក Photo Picker
        launch()	ចាប់ផ្ដើមបើក Picker
        PickVisualMediaRequest	កំណត់ប្រភេទ Media ដែលចង់ជ្រើសរើស
         */

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.clickable{
                picker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
            }
        ) {
            Avatar(name = fullName,imageUri=imageUri, size = 110)
            Spacer(Modifier.height(6.dp))
            Text("Tap to change photo", color = Purple, fontSize = 13.sp)
        }

        OutlinedTextField(
            value = fullName, onValueChange = {fullName=it},
            label = { Text("Full name") }, singleLine = true,
            shape = RoundedCornerShape(16.dp),modifier= Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = email, onValueChange = {email=it},
            label = { Text("Email") }, singleLine = true,
            shape = RoundedCornerShape(16.dp),modifier= Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = imageUrlText, onValueChange = {imageUrlText=it},
            label = { Text("Image URL") }, singleLine = true,
            shape = RoundedCornerShape(16.dp),modifier= Modifier.fillMaxWidth()
        )
        OutlinedButton(
            onClick = {
                if (imageUrlText.startsWith("http")) imageUri = imageUrlText.trim()
            },
            enabled = imageUrlText.startsWith("http"),
            modifier = Modifier.fillMaxWidth()
        ) { Text("Use this URL")}
        if (imageUri !=null){
            OutlinedButton(onClick = { imageUri=null },
                modifier = Modifier.fillMaxWidth()
                ) { Text("Remove photo")}
        }
        /*
        Toast គឺជា Android Component ដែលប្រើសម្រាប់បង្ហាញសារជូនដំណឹងខ្លីៗ
        makeText() គឺជា Function សម្រាប់បង្កើត Toast Message
         */
        Button(onClick = {
            userPrefs.updateProfile(fullName.trim(),email.trim(),imageUri)
            Toast.makeText(context,"Profile updated", Toast.LENGTH_SHORT).show()
            navController.popBackStack()
        },
            enabled = canSave,
            modifier = Modifier.fillMaxWidth().height(54.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Purple, contentColor = Color.White)
        ) { Text("Save", fontWeight = FontWeight.Bold)}
    }

    
}

