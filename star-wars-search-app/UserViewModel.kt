package com.example.starwarssearchapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    private val repository =
        UserRepository()

    private val _state =
        MutableStateFlow<UiState>(
            UiState.Loading
        )

    val state: StateFlow<UiState> =
        _state

    init {
        loadUsers()
    }

    private fun loadUsers() {

        viewModelScope.launch {

            try {

                val users =
                    repository.getUsers()

                _state.value =
                    UiState.Success(users)

            } catch (e: Exception) {

                _state.value =
                    UiState.Error
            }
        }
    }
}

sealed class UiState {

    object Loading : UiState()

    object Error : UiState()

    data class Success(
        val users: List<User>
    ) : UiState()
}