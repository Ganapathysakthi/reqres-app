package com.example.reqresapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.reqresapp.ui.screens.LoginScreen
import com.example.reqresapp.ui.screens.UserListScreen
import com.example.reqresapp.ui.theme.AppTheme
import com.example.reqresapp.viewmodel.UserViewModel
import com.example.reqresapp.data.ApiClient
import com.example.reqresapp.data.db.AppDatabase
import com.example.reqresapp.data.repository.UserRepository
import androidx.room.Room

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "reqres.db").build()
        val repo = UserRepository(ApiClient.api, db.userDao())
        val vm = UserViewModel(repo)

        setContent {
            AppTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    AppNav(vm)
                }
            }
        }
    }
}

@Composable
fun AppNav(viewModel: UserViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(viewModel) {
                navController.navigate("users") {
                    popUpTo("login") { inclusive = true }
                }
            }
        }
        composable("users") {
            UserListScreen(viewModel)
        }
    }
}