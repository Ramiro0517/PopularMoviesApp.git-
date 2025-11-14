package com.example.appmovies.domain.usecase

import com.example.appmovies.domain.model.Movie
import com.example.appmovies.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMovieByIdUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    // Le pasamos el ID y nos devuelve un Flow con la película
    operator fun invoke(movieId: Int): Flow<Movie?> {
        return repository.getMovieById(movieId)
    }
}