package com.example.appmovies.di

import android.content.Context
import com.example.appmovies.data.api.ApiService
import com.example.appmovies.data.database.dao.MovieDao
import com.example.appmovies.data.database.entity.MovieEntity
import com.example.appmovies.data.repository.MovieRepositoryImpl
import com.example.appmovies.domain.repository.MovieRepository
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.ktx.analytics
import com.google.firebase.ktx.Firebase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.realm.kotlin.Realm
import io.realm.kotlin.RealmConfiguration
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    // Provee la instancia de Firebase Analytics
    @Provides
    @Singleton
    fun provideFirebaseAnalytics(@ApplicationContext context: Context): FirebaseAnalytics {
        return Firebase.analytics
    }
}

// di/DataModule.kt
@Module
@InstallIn(SingletonComponent::class)
object DataModule {
    // Provee Retrofit
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.themoviedb.org/3/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // Provee ApiService
    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }

    // Provee Realm
    @Provides
    @Singleton
    fun provideRealm(): Realm {
        val config = RealmConfiguration.create(schema = setOf(MovieEntity::class))
        return Realm.open(config)
    }

    // Provee el DAO de Realm
    @Provides
    @Singleton
    fun provideMovieDao(realm: Realm): MovieDao {
        return MovieDao(realm)
    }

    // Provee la implementación del Repositorio
    @Provides
    @Singleton
    fun provideMovieRepository(apiService: ApiService, movieDao: MovieDao): MovieRepository {
        return MovieRepositoryImpl(apiService, movieDao)
    }
}