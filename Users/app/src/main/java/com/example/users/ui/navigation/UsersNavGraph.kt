package com.example.users.ui.navigation

import android.net.Uri
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.users.data.User
import com.example.users.ui.AppViewModelProvider
import com.example.users.ui.home.HomeDestination
import com.example.users.ui.home.HomeScreen
import com.example.users.ui.home.HomeViewModel
import com.example.users.ui.user.UserDetailsDestination
import com.example.users.ui.user.UserDetailsScreen
import com.example.users.ui.user.UserDetailsViewModel
import com.google.gson.Gson

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun UsersNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = HomeDestination.route,
        modifier = modifier
    ) {

        composable(HomeDestination.route) {
            HomeScreen(
                onUserClick = { user ->
                    val userJson = Uri.encode(Gson().toJson(user))
                    navController.navigate("${UserDetailsDestination.route}/$userJson")

                }

            )
        }

        composable(
            route = UserDetailsDestination.routeWithArgs,
            arguments = listOf(
                navArgument(UserDetailsDestination.userArg) {
                    type = NavType.StringType
                }
            )
        ) {
            val viewModel: UserDetailsViewModel = viewModel(
                factory = AppViewModelProvider.Factory
            )

            UserDetailsScreen(
                viewModel = viewModel,
                onBack = { navController.navigateUp() }
            )
        }
    }
}
