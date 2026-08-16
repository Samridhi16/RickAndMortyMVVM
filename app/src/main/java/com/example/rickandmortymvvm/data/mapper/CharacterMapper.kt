package com.example.rickandmortymvvm.data.mapper

import com.example.rickandmortymvvm.data.local.entity.CharacterEntity
import com.example.rickandmortymvvm.data.remote.dto.CharacterDto
import com.example.rickandmortymvvm.domain.model.Character

fun CharacterDto.toDomain(): Character {
    return Character(
        id = id,
        name = name,
        status = status,
        imageUrl = image
    )
}

fun CharacterEntity.toDomain(): Character {
    return Character(
        id = id,
        name = name,
        status = status,
        imageUrl = imageUrl
    )
}

fun Character.toEntity(): CharacterEntity {
    return CharacterEntity(
        id = id,
        name = name,
        status = status,
        imageUrl = imageUrl
    )
}
