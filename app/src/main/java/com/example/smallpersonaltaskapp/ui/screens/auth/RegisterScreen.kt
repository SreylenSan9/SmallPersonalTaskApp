package com.example.smallpersonaltaskapp.ui.screens.auth

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.smallpersonaltaskapp.ui.model.User
import com.example.smallpersonaltaskapp.data.preferences.UserPreferences
import com.example.smallpersonaltaskapp.ui.theme.DarkText
import com.example.smallpersonaltaskapp.ui.theme.Purple
import com.example.smallpersonaltaskapp.ui.theme.PurpleLight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(modifier: Modifier,navController: NavController) {

    val context = LocalContext.current
    val userPrefs = remember { UserPreferences(context) }

    //---------------------------------------------------
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    //---------------------------------------------------
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmpasswordVisible by remember { mutableStateOf(false) }

    val canSubmit =fullName.isNotBlank()&&
            email.contains("@")&&
            password.length>=6 &&
            password==confirmPassword

    val placeholderGray = Color(0xFF94A3B8)

    Scaffold(
        topBar = {
            TopAppBar(title = {
                 Box(
                     modifier = Modifier.size(50.dp)
                         .clip(CircleShape)
                         .border(width = 1.dp, color = Color.LightGray,CircleShape)
                         .clickable { navController.popBackStack() },

                     contentAlignment = Alignment.Center

                 ){
                     Icon(imageVector = Icons.Default.ArrowBack,"back")
                 }
            })
        },
        modifier = modifier.fillMaxSize()) { innerPadding->
        Column(modifier = Modifier.fillMaxSize()
            .padding(innerPadding)
            .imePadding()
            .verticalScroll(rememberScrollState()),

           horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top

            ){
            Box(
                modifier = Modifier.size(58.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .border(width = 1.dp, color = Color.LightGray,RoundedCornerShape(14.dp))
                    .background(color = Purple),


                contentAlignment = Alignment.Center

            ){
                Icon(
                    imageVector = Icons.Outlined.CheckCircle,
                    "back",
                    tint = Color.White,
                    )
            }
            Box(modifier = Modifier.padding(horizontal = 10.dp)){
                Text(
                    text = "Create your Account ✨",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkText,
                    lineHeight = 34.sp
                )
            }
            Box(modifier = Modifier.padding(horizontal = 10.dp)){
                Text(
                    text = "Start building daily habits at your own pace",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray,
                    lineHeight = 34.sp
                )
            }
            //name

            Text("FullName",
                modifier = Modifier
                .fillMaxWidth()
                .padding(start = 35.dp, top = 20.dp, bottom = 5.dp),
                fontWeight = FontWeight.SemiBold
            )
            OutlinedTextField(
                value = fullName,
                onValueChange = {fullName=it},
                modifier = Modifier.width(350.dp).background(color = PurpleLight),
                singleLine = true,
                shape = RoundedCornerShape(20),
                placeholder = {
                    Text(
                        text = "your full name",
                        color = Color.Gray,
                        fontSize = 16.sp
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.PersonOutline,
                        contentDescription = "Full Name Icon",
                        tint = Color.Gray
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = PurpleLight,
                    unfocusedContainerColor = PurpleLight,
                    focusedTextColor = DarkText,
                    unfocusedTextColor = DarkText,
                    focusedPlaceholderColor = Color.Gray,
                    unfocusedPlaceholderColor = Color.Gray)
            )
            //email
            Text("Email",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 35.dp, top = 20.dp, bottom = 5.dp),
                fontWeight = FontWeight.SemiBold
            )
            OutlinedTextField(
                value = email,
                onValueChange = {email=it},
                modifier = Modifier.width(350.dp).background(color = PurpleLight),
                singleLine = true,
                shape = RoundedCornerShape(20),
                placeholder = {
                    Text(
                        text = "youremail@.com",
                        color = Color.Gray,
                        fontSize = 16.sp
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Email,
                        contentDescription = "Email Icon",
                        tint = Color.Gray
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = PurpleLight,
                    unfocusedContainerColor = PurpleLight,
                    focusedTextColor = DarkText,
                    unfocusedTextColor = DarkText,
                    focusedPlaceholderColor = Color.Gray,
                    unfocusedPlaceholderColor = Color.Gray
                )
            )
            //pass
            Text("Password",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 35.dp, top = 20.dp, bottom = 5.dp),
                fontWeight = FontWeight.SemiBold
            )
            OutlinedTextField(
                value = password,
                onValueChange = {password=it},
                modifier = Modifier.width(350.dp).background(color = PurpleLight),
                singleLine = true,
                shape = RoundedCornerShape(20),
                placeholder = {
                    Text(
                        text = " password",
                        color = Color.Gray,
                        fontSize = 16.sp
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Shield,
                        contentDescription = "pass Icon",
                        tint = Color.Gray
                    )
                },
                trailingIcon = {


                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if(passwordVisible){
                                Icons.Outlined.Visibility
                            }else{
                                Icons.Outlined.VisibilityOff
                            },
                            contentDescription = "Show or hide pass",
                            tint = placeholderGray
                        )
                    }
                },
                visualTransformation = if (passwordVisible){
                    VisualTransformation.None
                }else{
                    PasswordVisualTransformation()
                },
                colors = OutlinedTextFieldDefaults.colors( focusedContainerColor = PurpleLight,
                    unfocusedContainerColor = PurpleLight,
                    focusedTextColor = DarkText,
                    unfocusedTextColor = DarkText,
                    focusedPlaceholderColor = Color.Gray,
                    unfocusedPlaceholderColor = Color.Gray)
            )
            Text("Confirm Password",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 35.dp, top = 20.dp, bottom = 5.dp),
                fontWeight = FontWeight.SemiBold
            )
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = {confirmPassword=it},
                modifier = Modifier.width(350.dp).background(color = PurpleLight),
                singleLine = true,
                shape = RoundedCornerShape(20),
                placeholder = {
                    Text(
                        text = "confirm password",
                        color = Color.Gray,
                        fontSize = 16.sp
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Shield,
                        contentDescription = "pass Icon",
                        tint = Color.Gray
                    )
                },
                trailingIcon = {

                    IconButton(onClick = { confirmpasswordVisible = !confirmpasswordVisible }) {
                        Icon(
                            imageVector = if(confirmpasswordVisible){
                                Icons.Outlined.Visibility
                            }else{
                                Icons.Outlined.VisibilityOff
                            },
                            contentDescription = "Show or hide pass",
                            tint = placeholderGray
                        )
                    }
                },
                visualTransformation = if (confirmpasswordVisible){
                    VisualTransformation.None
                }else{
                    PasswordVisualTransformation()
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = PurpleLight,
                    unfocusedContainerColor = PurpleLight,
                    focusedTextColor = DarkText,
                    unfocusedTextColor = DarkText,
                    focusedPlaceholderColor = Color.Gray,
                    unfocusedPlaceholderColor = Color.Gray
                )
            )

            Spacer(Modifier.height(30.dp))
            Button(
                onClick = {
                    userPrefs.saveUser(
                        User(
                            id=1,
                            fullName=fullName.trim(),
                            email=email,
                            password=password
                        )
                    )
                    Toast.makeText(context,"Account created", Toast.LENGTH_SHORT).show()
                    navController.navigate("login"){
                        popUpTo("register"){inclusive=true}
                    }
                },
                enabled = canSubmit,
                modifier = Modifier
                    .width(350.dp)
                    .height(56.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Purple,
                    contentColor = Color.White,
                    disabledContainerColor = Purple,
                    disabledContentColor = Color.White
                )
            ) {
                Text("Create Account", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

        }

    }

}
