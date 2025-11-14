// Archivo: src/main/java/com/example/popularmovies/presentation/AppNavigation.kt

package com.example.appmovies.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.appmovies.domain.model.Movie
import com.example.appmovies.presentation.detail.MovieDetailScreen
import com.example.appmovies.presentation.movielist.MovieListScreen

import com.google.gson.Gson

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "movie_list") {

        // 1. Pantalla de la lista de películas
        composable("movie_list") {
            MovieListScreen(
                onMovieClick = { movie ->
// Navega a la   pantalla de detalle pasando el objeto Movie como un JSON string
                    //val movieJson = Gson().toJson(movie)
                    navController.navigate("movie_detail/${movie.id}")
                }
            )
        }

        // 2. Pantalla de detalle de la película
        composable(
            route = "movie_detail/{movieId}",
    arguments = listOf(navArgument("movieId") { type = NavType.IntType })
    ) { backStackEntry ->
        // Extrae el JSON, lo convierte de nuevo a un objeto Movie y lo pasa a la pantalla
        //val movieJson = backStackEntry.arguments?.getString("movieJson")
          //  val movie = Gson().fromJson(movieJson, Movie::class.java)
            //MovieDetailScreen(movie = movie)
            MovieDetailScreen()
        }
    }
}