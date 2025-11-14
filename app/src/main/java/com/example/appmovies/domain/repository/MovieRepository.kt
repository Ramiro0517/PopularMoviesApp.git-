package com.example.appmovies.domain.repository

import com.example.appmovies.domain.model.Movie
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    fun getPopularMovies(): Flow<List<Movie>>
    suspend fun refreshPopularMovies()
    suspend fun needsRefresh(): Boolean
    fun getMovieById(movieId: Int): Flow<Movie?>
}