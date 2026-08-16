package com.example.rickandmortymvvm.data.repository

import com.example.rickandmortymvvm.data.local.dao.CharacterDao
import com.example.rickandmortymvvm.data.mapper.toDomain
import com.example.rickandmortymvvm.data.mapper.toEntity
import com.example.rickandmortymvvm.data.remote.api.CharacterApi
import com.example.rickandmortymvvm.domain.model.Character
import com.example.rickandmortymvvm.domain.repository.CharacterRepository
import com.example.rickandmortymvvm.util.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val characterApi: CharacterApi,
    private val characterDao: CharacterDao
): CharacterRepository {
    override suspend fun getCharacters(): Resource<List<Character>> = withContext(Dispatchers.IO) {
        val cached = characterDao.getAll()
        if (cached.isNotEmpty()) {
            return@withContext Resource.Success(cached.map { it.toDomain() })
        }
        try {
            val response = characterApi.getCharacters()
            if (response.isSuccessful) {
                val characters = response.body()?.results?.map { it.toDomain() } ?: emptyList()
                characterDao.deleteAll()
                characterDao.insertAll(characters.map { it.toEntity() })
                Resource.Success(characters)
            } else {
                Resource.Error("Network Error: ${response.code()}")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "An unknown error occurred")
        }
    }
}
