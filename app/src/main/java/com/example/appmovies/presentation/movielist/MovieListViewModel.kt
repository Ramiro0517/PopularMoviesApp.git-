package com.example.appmovies.presentation.movielist

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appmovies.domain.model.Movie
import com.example.appmovies.domain.usecase.GetPopularMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieListViewModel @Inject constructor(
    private val getPopularMoviesUseCase: GetPopularMoviesUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<MovieListUiState>(MovieListUiState.Loading)
    val uiState: StateFlow<MovieListUiState> = _uiState

    init {
        loadMovies()
    }

    fun loadMovies(forceRefresh: Boolean = false) {
        viewModelScope.launch {
            _uiState.value = MovieListUiState.Loading
            try {
                if (forceRefresh) {
                    getPopularMoviesUseCase.forceRefresh()
                }
                getPopularMoviesUseCase.fetchAndObserve()
                    .collect { movies ->
                        Log.d("MOVIES_APP", "ViewModel: Colectando del UseCase. Número de películas: ${movies.size}.")
                        if (movies.isNotEmpty()) {
                            _uiState.value = MovieListUiState.Success(movies)
                        } else {
                            Log.w("MOVIES_APP", "ViewModel: La lista de películas recibida está vacía.")
                        }
                    }
            } catch (e: Exception) {
                _uiState.value = MovieListUiState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}

sealed interface MovieListUiState {
    data object Loading : MovieListUiState
    data class Success(val movies: List<Movie>) : MovieListUiState
    data class Error(val message: String) : MovieListUiState
}