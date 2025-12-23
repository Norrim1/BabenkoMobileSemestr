package com.example.users

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.users.ui.navigation.UsersNavHost

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun UsersApp(navController: NavHostController = rememberNavController()) {
    UsersNavHost(navController = navController)
}