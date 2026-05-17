package com.example.movieapp.widgets

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.movieapp.R
import com.example.movieapp.model.Movie
import com.example.movieapp.model.getMovies
import coil3.request.ImageRequest
import androidx.compose.ui.platform.LocalContext
import coil3.request.placeholder
import coil3.request.error

@Composable
fun MovieCellView(movie: Movie, onClick: () -> Unit) {
    var isExpanded by remember{ mutableStateOf(value = false) }
    Card(Modifier
            .padding(30.dp).clickable{
            onClick()
        },
        RoundedCornerShape(
            corner = CornerSize(12.dp)
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 10.dp),
    ) {
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
        ) {
            AsyncImage(
                modifier = Modifier
                    .size(100.dp)
                    .clip(shape = CircleShape).align(alignment = Alignment.CenterVertically),
                model = ImageRequest.Builder(LocalContext.current)
                    .data(movie.images.first())
                    .placeholder(R.drawable.keyboard_arrow_down) // Use the XML drawable resource ID directly here
                    .error(R.drawable.keyboard_arrow_down)       // Optional fallback if the network fails
                    .build(),
                contentScale = ContentScale.Crop,
                contentDescription = movie.id)
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Name: ${movie.title}")
                Text("Actors: ${movie.actors}")
                Text("Directors: ${movie.director}")
                Text("Rating: ${movie.rating}")
                AnimatedArrowButton(isExpanded, onClick = {
                    isExpanded = !isExpanded
                })
                if (isExpanded) {
                    Text("Plot: ${movie.plot}")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MovieCellPreview() {
    PreviewLayout {
        MovieCellView(movie = getMovies()[0]){}
    }
}

