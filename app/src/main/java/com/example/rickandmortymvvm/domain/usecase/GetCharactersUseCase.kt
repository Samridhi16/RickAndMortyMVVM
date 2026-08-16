package com.example.rickandmortymvvm.domain.usecase

import com.example.rickandmortymvvm.domain.repository.CharacterRepository
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke() = repository.getCharacters()
}


/*
A Use Case (also called an Interactor) acts as a bridge between the Data Layer (Repositories) and the Presentation Layer (ViewModels).
While it might seem like extra work for a simple app, here is why we use them in professional Android development:
1. Separation of Business Logic
The ViewModel should only care about how to display data (UI state). The Use Case cares about what the app actually does (Business Logic).
- Without Use Case: Your ViewModel becomes bloated with logic for sorting, filtering, or combining data from multiple repositories.
- With Use Case: The ViewModel just calls invoke() and gets the result.
2. Reusability
If you have two different screens that need the same character list (e.g., a "Home" screen and a "Search" screen), you don't want to duplicate the logic in two different ViewModels. You just inject the same GetCharactersUseCase into both.
3. Single Responsibility (SRP)
Each Use Case should do one thing. This makes your code much easier to read, test, and debug.
- GetCharactersUseCase -> Fetches characters.
- GetCharacterDetailsUseCase -> Fetches a single character.
- ToggleFavoriteUseCase -> Saves/removes a favorite.

4. Easier Testing
Since Use Cases are pure Kotlin classes that only depend on an abstraction (the CharacterRepository interface), you can easily write unit tests for them without needing to run an Android emulator.
 */