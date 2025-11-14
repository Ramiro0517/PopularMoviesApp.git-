package com.example.appmovies.domain.usecase

import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.logEvent
import javax.inject.Inject

// Caso de uso para registrar el evento en Firebase
class TrackMovieViewUseCase @Inject constructor(private val firebaseAnalytics: FirebaseAnalytics) {
    operator fun invoke(movieId: Int, movieTitle: String) {
        firebaseAnalytics.logEvent("view_movie_detail") {
            param("movie_id", movieId.toLong())
            param("movie_title", movieTitle)
        }
    }
}