package com.example.smallpersonaltaskapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.Note
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.smallpersonaltaskapp.ui.components.TopAppBarTask
import com.example.smallpersonaltaskapp.data.preferences.UserPreferences
import com.example.smallpersonaltaskapp.ui.screens.auth.UserProfile
import com.example.smallpersonaltaskapp.ui.screens.task.AllTaskListScreen
import com.example.smallpersonaltaskapp.ui.screens.task.AnalysisTaskScreen
import com.example.smallpersonaltaskapp.ui.screens.task.HomeScreen
import com.example.smallpersonaltaskapp.ui.screens.task.TaskList
import com.example.smallpersonaltaskapp.ui.theme.Purple
import com.example.smallpersonaltaskapp.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainHomeScreen(modifier: Modifier = Modifier,
                   navController: NavController,
                   viewModel: TaskViewModel
) {

    var seleteTab = remember {
        mutableIntStateOf(0)
    }
    val context = LocalContext.current
    val userPrefs = remember { UserPreferences(context) }

    Scaffold(
         topBar = {
             TopAppBar(title = {
                TopAppBarTask(selectedScreen = seleteTab.intValue,navController=navController)
             })
         },
        bottomBar = {
            NavigationBar() {
                NavigationBarItem(
                    selected = seleteTab.intValue==0,
                    onClick = {
                        seleteTab.intValue=0
                    },
                    icon={
                        Icon(Icons.Default.Home, contentDescription = "Home")
                    },
                    label = {
                        Text("Home")
                    }
                )
                NavigationBarItem(
                    selected = seleteTab.intValue==1,
                    onClick = {
                        seleteTab.intValue=1
                    },
                    icon={
                        Icon(Icons.Outlined.Note, contentDescription = "Plan")
                    },
                    label = {
                        Text("Plan")
                    }
                )
                NavigationBarItem(
                    selected = seleteTab.intValue==2,
                    onClick = {
                        seleteTab.intValue=2
                    },
                    icon={
                        Icon(Icons.Outlined.Analytics, contentDescription = "Analytics")
                    },
                    label = {
                        Text("Status")
                    }
                )

                NavigationBarItem(
                    selected = seleteTab.intValue==3,
                    onClick = {
                        seleteTab.intValue=3
                    },
                    icon={
                        Icon(Icons.Default.Person, contentDescription = "profile")
                    },
                    label = {
                        Text("Profile")
                    }
                )
//                NavigationBarItem(
//                    selected = seleteTab.intValue==4,
//                    onClick = {
//                        seleteTab.intValue=4
//                    },
//                    icon={
//                        Icon(Icons.Default.Settings, contentDescription = "setting")
//                    },
//                    label = {
//                        Text("Setting")
//                    }
//                )

            }
        },

        floatingActionButton = {
            if (seleteTab.intValue==0 || seleteTab.intValue==1){
                FloatingActionButton(
                    modifier= Modifier.wrapContentWidth(),
                    shape = RoundedCornerShape(16.dp),
                    containerColor = Purple,
                    contentColor = Color.White,
                    onClick = {
                      if(userPrefs.isLoggedIn()){
                          navController.navigate("addTask")
                      }else{
                          navController.navigate("login")
                      }
                    }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add"
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(text = "Add Task")
                    }
                }
            }

        },
        modifier = modifier.fillMaxSize()) {innerPadding->
        Column(modifier=modifier.padding(innerPadding)
          //  .border(1.dp, color = Color.Red)
            .fillMaxSize().padding(15.dp))
        {

            when(seleteTab.intValue){

                0-> {
                    HomeScreen(
                        navController = navController,
                        viewModel=viewModel

                    )
                }
                1->{
                    AllTaskListScreen(navController = navController,viewModel = viewModel)
                }
                2->{

                    AnalysisTaskScreen(viewModel = viewModel)
                }
                3->{

                    UserProfile(navController = navController,viewModel=viewModel)
                }
            }
        }
    }
}