package com.example.appmovies.data.repository


import android.util.Log
import com.example.appmovies.BuildConfig
import com.example.appmovies.data.api.ApiService
import com.example.appmovies.data.database.dao.MovieDao
import com.example.appmovies.data.mapper.toDomain
import com.example.appmovies.data.mapper.toEntity
import com.example.appmovies.domain.model.Movie
import com.example.appmovies.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class MovieRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val movieDao: MovieDao
) : MovieRepository {

    override fun getPopularMovies(): Flow<List<Movie>> {
        // Devuelve el Flow directamente desde la base de datos (fuente de la verdad).
        return movieDao.getAllMovies().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun refreshPopularMovies() {
        // Obtiene de la API, guarda en la base de datos y la UI se actualiza automáticamente.
        try {
            Log.d("MOVIES_APP", "refreshPopularMovies: Haciendo llamada a la API...")
            val response = apiService.getPopularMovies(apiKey = BuildConfig.TMDB_API_KEY) // O tu método actual
            Log.d("MOVIES_APP", "refreshPopularMovies: API respondió con ÉXITO. Películas: ${response.results.size}")

            val entities = response.results.map { it.toEntity() }
            movieDao.insertMovies(entities)
            Log.d("MOVIES_APP", "refreshPopularMovies: Guardadas ${entities.size} películas en Realm.")
        } catch (e: Exception) {
            Log.e("MOVIES_APP", "refreshPopularMovies: Error en la llamada o guardado", e)
        }
    }

    override suspend fun needsRefresh(): Boolean {
        return movieDao.isEmpty()
    }

    override fun getMovieById(movieId: Int): Flow<Movie?> {
        // Obtenemos la película desde Realm y la mapeamos al dominio
        return movieDao.getMovieById(movieId).map { it?.toDomain() }
    }
}