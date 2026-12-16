package com.example.orientationchangewithviewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update


//we could save more sate variables here inside the MainUIState data class
//NOTE: The state here is immutable, can only be changed by creating a new object
data class MainUiState(
    val counter: Int = 0,
    val name: String = ""
)

class MainViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MainUiState())

    //exposes this publicly to others - as readonly (not muteable)
    //all changes to data happens via methods
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    fun changeName(name: String) {
        _uiState.update { currentState -> currentState.copy(name = name) }
    }

    fun incrementCounter() {
        _uiState.update { currentState ->
            currentState.copy(counter = currentState.counter + 1)
        }
    }

    fun decrementCounter() {
        _uiState.update { currentState ->
            currentState.copy(counter = currentState.counter - 1)
        }
    }

    fun resetCounter() {
        _uiState.update { currentState ->
            currentState.copy(counter = 0)
        }
    }
}
