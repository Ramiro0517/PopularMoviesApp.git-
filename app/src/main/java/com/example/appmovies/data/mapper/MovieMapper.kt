package com.example.appmovies.data.mapper



import com.example.appmovies.data.database.entity.MovieEntity
import com.example.appmovies.data.model_dto.MovieDto
import com.example.appmovies.domain.model.Movie

// aqui convierto DTO y Entidad al modelo de Dominio para mantener la independencia de capas.
fun MovieDto.toDomain(): Movie {
    return Movie(id = this.id,
        title = this.title,
        overview = this.overview,
        posterPath = "https://image.tmdb.org/t/p/w500${this.poster_path}",
        releaseDate = this.release_date,
        voteAverage = this.vote_average
    )
}

fun MovieDto.toEntity(): MovieEntity {
    return MovieEntity().apply {
        id = this@toEntity.id
        title = this@toEntity.title
        overview = this@toEntity.overview
        posterPath = "https://image.tmdb.org/t/p/w500${this@toEntity.poster_path}"
        releaseDate = this@toEntity.release_date
        voteAverage = this@toEntity.vote_average
    }
}

fun MovieEntity.toDomain(): Movie {
    return Movie(
        id = this.id,
        title = this.title,
        overview = this.overview,
        posterPath = this.posterPath ?: "",
        releaseDate = this.releaseDate,
        voteAverage = this.voteAverage
    )
}