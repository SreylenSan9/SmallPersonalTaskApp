package com.example.smallpersonaltaskapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.smallpersonaltaskapp.navigation.AppNavigation
import com.example.smallpersonaltaskapp.ui.theme.SmallPersonalTaskAppTheme
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.PersistableBundle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.LaunchedEffect
import androidx.core.content.ContextCompat
import com.example.smallpersonaltaskapp.ui.notification.NotificationHelper

class MainActivity : ComponentActivity() {


    // 1) ត្រៀមកញ្ចក់សុំ permission (ដាក់ក្រៅ onCreate, ក្នុង class)
    private val notificationPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // 2) សុំ permission (Android 13+ ហើយមិនទាន់មានសិទ្ធិ)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(
                this, Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            notificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
        setContent {
            SmallPersonalTaskAppTheme {

                AppNavigation()
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SmallPersonalTaskAppTheme {

    }
}