package com.example.showlist_mvvm

import retrofit2.http.GET

interface APIService {

    @GET("posts/1/comments")
    suspend fun getPost(): List<Post>
}