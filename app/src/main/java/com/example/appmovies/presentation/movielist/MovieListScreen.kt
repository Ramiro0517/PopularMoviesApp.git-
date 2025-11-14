package com.example.appmovies.presentation.movielist

import android.util.Log
import androidx.compose.animation.core.copy
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.appmovies.domain.model.Movie
import com.example.appmovies.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieListScreen(onMovieClick: (Movie) -> Unit) {
    val viewModel: MovieListViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Películas Populares") }) }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            when (val state = uiState) {
                is MovieListUiState.Loading -> {
                    Log.d("MOVIES_APP", "UI: Mostrando estado Loading")
                    CircularProgressIndicator()
                }
                is MovieListUiState.Error -> {
                    Log.d("MOVIES_APP", "UI: Mostrando estado Error")
                    Text("Error: ${state.message}")
                }
                is MovieListUiState.Success -> {
                    Log.d("MOVIES_APP", "UI: Entrando en estado Success con ${state.movies.size} películas.")
                    LazyVerticalGrid(columns = GridCells.Adaptive(minSize = 128.dp)) {
                        items(state.movies) { movie ->
                            MovieItem(movie = movie, onClick = { onMovieClick(movie) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MovieItem(movie: Movie, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth() // Ocupa el ancho de la celda del grid
            .aspectRatio(0.66f) // Obliga a tener una altura (proporción de póster)
            .clickable(onClick = onClick)
            .border(1.dp, Color.Red), // <-- BORDE ROJO PARA VER EL CONTENEDOR
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(contentAlignment = Alignment.BottomCenter) {
            // Imagen de fondo
            AsyncImage(
                model = movie.posterPath,
                contentDescription = "Póster de ${movie.title}",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                // Cambia esto por un recurso de placeholder que tengas en tu app
                error = painterResource(id = R.drawable.ic_launcher_background)
            )

            // Título sobre la imagen
            Text(
                text = movie.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.5f))
                    .padding(8.dp),
                color = Color.White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
