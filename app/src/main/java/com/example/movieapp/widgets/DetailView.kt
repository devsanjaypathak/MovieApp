package com.example.movieapp.widgets

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.movieapp.model.getMovies
import kotlinx.coroutines.newSingleThreadContext

@Composable
fun DetailView(navController: NavController, movieID: String?){
    val movie = remember(movieID) {
        getMovies().find { it.id == movieID } ?: getMovies().first() // Fallback if not found
    }
    Scaffold(
        topBar = {
            DetailTopBar(navController)
        }) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            MovieCellView(
                movie = movie
            ){}
            Text(movie.plot, modifier = Modifier.padding(16.dp))
        }
    }

}

@Composable
fun DetailTopBar(navController: NavController){
    Row(modifier = Modifier
        .fillMaxWidth()
        .statusBarsPadding()
        .height(56.dp)
        .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically) {
        BackNavigationButton {
            Log.d("NavDetail", "Nav Detail POP")
            navController.navigateUp()
        }
    }
}

@Composable
fun BackNavigationButton(onClick: () -> Unit){
    IconButton(onClick = onClick) {
        Icon(
            imageVector = Icons.AutoMirrored.Default.ArrowBack,
            contentDescription = "Back Button"
        )

    }
}