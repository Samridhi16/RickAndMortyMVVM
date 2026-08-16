package com.example.rickandmortymvvm.di

import com.example.rickandmortymvvm.data.repository.CharacterRepositoryImpl
import com.example.rickandmortymvvm.domain.repository.CharacterRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindRepository(impl: CharacterRepositoryImpl): CharacterRepository
}
