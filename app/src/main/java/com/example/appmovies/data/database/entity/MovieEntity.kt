package com.example.appmovies.data.database.entity

import io.realm.kotlin.types.RealmObject
import io.realm.kotlin.types.annotations.PrimaryKey

class MovieEntity : RealmObject {
    @PrimaryKey
    var id: Int = 0
    var title: String = ""
    var overview: String = ""
    var posterPath: String? = ""
    var releaseDate: String = ""
    var voteAverage: Double = 0.0
}