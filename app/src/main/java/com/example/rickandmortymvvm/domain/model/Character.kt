package com.example.rickandmortymvvm.domain.model

// Domain models should be pure kotlin functions
// Domain model represents business data used by the app.
// It should be clean and independent.
data class Character(
    val id: Int,
    val name: String,
    val status: String,
    val imageUrl: String
)

//The Data Layer should know about the Domain Layer. It's the data layer's job to provide data in a format the domain understands.
//Your domain model remains a "Pure Kotlin" class with zero dependencies on Android or Room libraries.
//If we put toEntity() in Character.kt, your Domain Layer now depends on your Data Layer (Circular Dependency).