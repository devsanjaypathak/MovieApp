package com.example.movieapp.movieNav

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.movieapp.widgets.DetailView
import com.example.movieapp.widgets.HomeView

enum class MovieScreens {
    HomeScreen,
    DetailScreen;

    companion object {
        fun fromRoute(route: String?): MovieScreens =
            when (route?.substringBefore(delimiter = "/")) {
                HomeScreen.name -> MovieScreens.HomeScreen
                DetailScreen.name -> MovieScreens.DetailScreen
                null -> MovieScreens.HomeScreen
                else -> throw IllegalArgumentException("Route $route is not recognized")
            }
    }
}

@Composable
fun MovieNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = MovieScreens.HomeScreen.name
    ) {
        composable(MovieScreens.HomeScreen.name) {
            HomeView(navController = navController)
        }

        composable(
            MovieScreens.DetailScreen.name + "/{movie}",
            arguments = listOf(
                navArgument(name = "movie") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            DetailView(navController, backStackEntry.arguments?.getString("movie"))
        }
    }

}