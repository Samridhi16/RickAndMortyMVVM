package com.example.rickandmortymvvm.ui.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmortymvvm.domain.model.Character
import com.example.rickandmortymvvm.domain.usecase.GetCharactersUseCase
import com.example.rickandmortymvvm.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


data class CharacterUiState(
    val isLoading: Boolean = false,
    val characters: List<Character> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class CharacterViewModel @Inject constructor(
    private val getCharactersUseCase: GetCharactersUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(CharacterUiState(isLoading = true))
    val uiState: StateFlow<CharacterUiState> = _uiState.asStateFlow()

    init {
        fetchCharacters()
    }

    fun fetchCharacters() {
        _uiState.value = CharacterUiState(isLoading = true)
        viewModelScope.launch {
            when (val result = getCharactersUseCase()) {
                is Resource.Success -> {
                    _uiState.value = CharacterUiState(characters = result.data ?: emptyList())
                }
                is Resource.Error -> {
                    _uiState.value = CharacterUiState(error = result.message ?: "An unknown error occurred")
                }
                is Resource.Loading -> {
                    _uiState.value = CharacterUiState(isLoading = true)
                }
            }
        }
    }
}
/*
The choice between a data class and a sealed class for UI state depends on how you want your screen to behave. Both are valid, but they represent different philosophies:
1. The data class Approach (Your Current Code)
This is often called Persistent State.
Why use it? It allows for non-exclusive states. For example, you can show the existing list of characters while isLoading is true (like a "pull-to-refresh" or "loading more" scenario).
The Power of .copy(): You can update only one part of the state without losing the others.
Example:
Kotlin
_uiState.value = _uiState.value.copy(isLoading = true) // Keeps characters on screen while loading

2. The sealed class Approach
This represents Mutually Exclusive States.
Why use it? If your screen is strictly in one state at a time (it's either a full-screen loader, a full-screen error, or the data list).
Example:
Kotlin
sealed class CharacterUiState {
    object Loading : CharacterUiState()
    data class Success(val characters: List<Character>) : CharacterUiState()
    data class Error(val message: String) : CharacterUiState()
}
Pros: It’s impossible to have an "invalid state" (like having both a list of characters AND an error message at the same time).
Cons: It’s harder to show a
 */