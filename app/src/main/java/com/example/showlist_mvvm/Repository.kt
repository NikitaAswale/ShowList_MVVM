package com.example.showlist_mvvm

import java.lang.Exception

class Repository {

private val apiService = RetrofitInstance.api

    suspend fun getPost(): List<Post> {
        return try {
            apiService.getPost()
        } catch (e: kotlin.Exception) {
            emptyList()
        }
    }
}