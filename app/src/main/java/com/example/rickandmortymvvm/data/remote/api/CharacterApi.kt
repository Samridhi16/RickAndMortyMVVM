package com.example.rickandmortymvvm.data.remote.api

import com.example.rickandmortymvvm.data.remote.dto.CharacterResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface CharacterApi {
    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int = 1): Response<CharacterResponseDto>
}