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
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _loginState = MutableStateFlow<AuthResult?>(null)
    val loginState: StateFlow<AuthResult?> = _loginState

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _error.value = "Todos los campos son obligatorios."
            return
        }

        viewModelScope.launch {
            try {
                _error.value = null // Clear previous error
                val result = authRepository.login(email, password)
                _loginState.value = result
            } catch (e: FirebaseAuthException) {
                _error.value = when (e.errorCode) {
                    "ERROR_INVALID_EMAIL", "auth/invalid-email" -> "El formato del correo electrónico no es válido."
                    "ERROR_WRONG_PASSWORD", "auth/wrong-password" -> "La contraseña es incorrecta."
                    "ERROR_USER_NOT_FOUND", "auth/user-not-found", "auth/invalid-credential" -> "El correo o la contraseña son incorrectos."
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
