package com.example.appmovies.data.database.dao

import com.example.appmovies.data.database.entity.MovieEntity
import io.realm.kotlin.Realm
import io.realm.kotlin.UpdatePolicy
import io.realm.kotlin.ext.query
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MovieDao @Inject constructor(private val realm: Realm) {

    fun getAllMovies(): Flow<List<MovieEntity>> {
        return realm.query<MovieEntity>().asFlow().map { it.list }
    }

    suspend fun insertMovies(movies: List<MovieEntity>) {
        realm.write {
            movies.forEach { movieEntity ->
                copyToRealm(movieEntity, UpdatePolicy.ALL)
            }
        }
    }

    suspend fun isEmpty(): Boolean {
        return realm.query<MovieEntity>().count().find() == 0L
    }

    fun getMovieById(movieId: Int): Flow<MovieEntity?> {
        return realm.query<MovieEntity>("id == $0", movieId).first().asFlow().map { it.obj }
    }
}