package com.example.appmovies.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map
import androidx.lifecycle.viewModelScope
import com.example.appmovies.domain.model.Movie
import com.example.appmovies.domain.usecase.GetMovieByIdUseCase
import com.example.appmovies.domain.usecase.TrackMovieViewUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

sealed interface MovieDetailUiState {
    data object Loading : MovieDetailUiState
    data class Success(val movie: Movie) : MovieDetailUiState
    data object Error : MovieDetailUiState // Un estado de error simple
}

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val getMovieByIdUseCase: GetMovieByIdUseCase,
    private val trackMovieViewUseCase: TrackMovieViewUseCase,
    savedStateHandle: SavedStateHandle // Hilt nos lo provee para acceder a los argumentos de navegación
) : ViewModel() {

    // Obtenemos el 'movieId' del SavedStateHandle
    private val movieId: Int = checkNotNull(savedStateHandle["movieId"])

    val uiState: StateFlow<MovieDetailUiState> = getMovieByIdUseCase(movieId)
        .filterNotNull() // Nos aseguramos de no procesar un resultado nulo
        .map<Movie, MovieDetailUiState> { movie ->
            // Cuando la película se carga, registramos el evento
            trackMovieView(movie)
            MovieDetailUiState.Success(movie)
        }
        .catch { emit(MovieDetailUiState.Error) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = MovieDetailUiState.Loading
        )

    private fun trackMovieView(movie: Movie) {
        trackMovieViewUseCase(movie.id, movie.title)
    }
}