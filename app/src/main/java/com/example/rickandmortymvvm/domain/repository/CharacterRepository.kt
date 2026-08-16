package com.example.rickandmortymvvm.domain.repository

import com.example.rickandmortymvvm.domain.model.Character
import com.example.rickandmortymvvm.util.Resource

interface CharacterRepository {

    suspend fun getCharacters(): Resource<List<Character>>
}
