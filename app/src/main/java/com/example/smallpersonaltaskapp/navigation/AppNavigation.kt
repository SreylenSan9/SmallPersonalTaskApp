package com.example.smallpersonaltaskapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.smallpersonaltaskapp.ui.MainHomeScreen
import com.example.smallpersonaltaskapp.ui.screens.auth.EditProfileScreen
import com.example.smallpersonaltaskapp.ui.screens.auth.LoginScreen
import com.example.smallpersonaltaskapp.ui.screens.auth.RegisterScreen
import com.example.smallpersonaltaskapp.ui.screens.auth.UserProfile
import com.example.smallpersonaltaskapp.ui.screens.task.EditTaskScreen
import com.example.smallpersonaltaskapp.ui.screens.task.addTaskScreen
import com.example.smallpersonaltaskapp.viewmodel.TaskViewModel


@Composable
fun AppNavigation(modifier: Modifier = Modifier) {

    val navController = rememberNavController()
    val viewModel: TaskViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "homescreen"
    ){
        composable("homescreen") {
            MainHomeScreen(navController=navController, viewModel = viewModel)
        }
        composable("register"){
            RegisterScreen(navController=navController, modifier = modifier)
        }
        composable("login") {
            LoginScreen(navController = navController, modifier = modifier)
        }
        composable("addTask") {
            addTaskScreen(navController = navController, modifier = modifier, viewModel = viewModel)
        }

        /*

        ប្រើ arguments ព្រោះយើងចង់ប្រាប់ Navigation ថា
        Screen នេះត្រូវទទួលទិន្នន័យឈ្មោះ taskId ហើយវាជាប្រភេទ Long
        listOf()= វាបង្កើត List សម្រាប់ដាក់ Arguments យើងអាចដាក់ Arguments ច្រើនបាន
        navArgument("taskId") វាបង្កើត Argument ឈ្មោះ taskId and use same name as route
        entry គឺជា Navigation Back Stack Entry ដែលផ្ទុកព័ត៌មានអំពី Screen បច្ចុប្បន្ន រួមទាំង Arguments ដែលបានបញ្ជូនមក
         */

        composable(
            "editTask/{taskId}",
            arguments = listOf(navArgument("taskId")
            {type= NavType.LongType})
        ){  entry->
            val id = entry.arguments?.getLong("taskId") ?: return@composable
            EditTaskScreen(
                modifier = modifier,
                taskId = id,
                navController=navController,
                viewModel = viewModel
            )
        }

        composable("account") { UserProfile(navController, viewModel) }
        composable("editProfile") { EditProfileScreen(navController) }


    }
}