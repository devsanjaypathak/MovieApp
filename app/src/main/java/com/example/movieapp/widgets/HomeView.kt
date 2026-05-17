package com.example.movieapp.widgets

import android.util.Log
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.movieapp.model.Movie
import com.example.movieapp.model.getMovies
import com.example.movieapp.movieNav.MovieNavigation
import com.example.movieapp.movieNav.MovieScreens
import com.example.movieapp.ui.theme.MovieAppTheme

@Composable
fun HomeView(navController: NavController) {
    Scaffold(topBar = {
        NavigationBar(containerColor = Color.Gray) {
            MovieNavTitleView()
        }
    }) { paddingValue ->
        Surface(modifier = Modifier.padding(paddingValue)) {
            LazyColumn() {
                items(
                    items = getMovies(),
                    key = { movie -> movie.id }
                ){ item ->
                    MovieCellView(movie = item) {
                        val navRoute = MovieScreens.DetailScreen.name+"/${item.id}"
                        Log.d("NavTag", "NavRoute: $navRoute")
                        navController.navigate(route = navRoute)
                    }
                }
            }
        }
    }
}

@Composable
private fun MovieNavTitleView() {
    Text("Movies", modifier = Modifier.fillMaxWidth().statusBarsPadding(),
        textAlign = TextAlign.Center)
}