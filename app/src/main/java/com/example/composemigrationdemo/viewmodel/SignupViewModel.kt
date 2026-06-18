package com.example.composemigrationdemo.viewmodel

import android.util.Patterns
import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

@Immutable
data class SignupUiState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val isSubmitting: Boolean = false,
) {
    val canSubmit: Boolean
        get() = Patterns.EMAIL_ADDRESS.matcher(email).matches() &&
            password.length >= 6 &&
            !isSubmitting
}

class SignupViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SignupUiState())
    val uiState: StateFlow<SignupUiState> = _uiState.asStateFlow()

    fun onEmailChanged(value: String) {
        _uiState.update { it.copy(email = value, emailError = null) }
    }

    fun onPasswordChanged(value: String) {
        _uiState.update { it.copy(password = value, passwordError = null) }
    }

    fun submit(onSuccess: () -> Unit) {
        val current = _uiState.value
        val emailError = if (Patterns.EMAIL_ADDRESS.matcher(current.email).matches()) {
            null
        } else {
            "Enter a valid email"
        }
        val passwordError = if (current.password.length >= 6) {
            null
        } else {
            "Use at least 6 characters"
        }

        if (emailError != null || passwordError != null) {
            _uiState.update {
                it.copy(emailError = emailError, passwordError = passwordError)
            }
            return
        }

        // Mock signup: no API call. A production app would launch a coroutine,
        // call a repository, expose loading/error state, then navigate on success.
        _uiState.update { it.copy(isSubmitting = true) }
        onSuccess()
        _uiState.update { it.copy(isSubmitting = false) }
    }
}

