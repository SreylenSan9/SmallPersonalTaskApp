package com.example.smallpersonaltaskapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.smallpersonaltaskapp.navigation.AppNavigation
import com.example.smallpersonaltaskapp.ui.theme.SmallPersonalTaskAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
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