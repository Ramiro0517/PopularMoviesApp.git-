package com.example.appmovies.domain.usecase

import com.example.appmovies.domain.model.Movie
import com.example.appmovies.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

// Este caso de uso aplica la lógica "offline-first"
class GetPopularMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend fun fetchAndObserve(): Flow<List<Movie>> {
        if (repository.needsRefresh()) {
            repository.refreshPopularMovies()
        }
        return repository.getPopularMovies()
    }

    suspend fun forceRefresh() {
        repository.refreshPopularMovies()
    }
}