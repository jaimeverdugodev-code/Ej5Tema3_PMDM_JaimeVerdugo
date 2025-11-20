package com.example.camisas_api.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.camisas_api.data.repository.AuthRepository
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuthException
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _registerState = MutableStateFlow<AuthResult?>(null)
    val registerState: StateFlow<AuthResult?> = _registerState

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun register(email: String, password: String, confirmPassword: String) {
        if (email.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
            _error.value = "Todos los campos son obligatorios."
            return
        }

        if (password != confirmPassword) {
            _error.value = "Las contraseñas no coinciden."
            return
        }

        viewModelScope.launch {
            try {
                _error.value = null // Clear previous error
                val result = authRepository.register(email, password)
                _registerState.value = result
            } catch (e: FirebaseAuthException) {
                _error.value = when (e.errorCode) {
                    "ERROR_INVALID_EMAIL", "auth/invalid-email" -> "El formato del correo electrónico no es válido."
                    "ERROR_EMAIL_ALREADY_IN_USE", "auth/email-already-in-use" -> "El correo electrónico ya está en uso."
                    "ERROR_WEAK_PASSWORD", "auth/weak-password" -> "La contraseña es demasiado débil. Debe tener al menos 6 caracteres."
                    else -> e.localizedMessage ?: "Ocurrió un error inesperado."
                }
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Ocurrió un error inesperado."
            }
        }
    }

    fun clearError() {
        _error.value = null
    }
}
