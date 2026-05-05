package com.example.fase3app.viewmodel

import androidx.lifecycle.ViewModel
import com.example.fase3app.data.AppRepository
import com.example.fase3app.model.Service
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AppViewModel : ViewModel() {

    private val repository = AppRepository()

    private val _uiState = MutableStateFlow(
        AppUiState(
            services = repository.getServices(),
            phases = repository.getProjectPhases(),
            categories = repository.getCategories(),
            actions = repository.getProjectActions(),
            requirements = repository.getRequirements(),
            clientProfile = repository.getClientProfile(),
            mission = repository.getMission(),
            vision = repository.getVision()
        )
    )

    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    fun login(email: String, password: String) {
        if (repository.login(email, password)) {
            _uiState.value = _uiState.value.copy(
                isLoggedIn = true,
                user = repository.getUser(),
                loginError = ""
            )
        } else {
            _uiState.value = _uiState.value.copy(
                loginError = "Correo o contraseña inválidos"
            )
        }
    }

    fun logout() {
        _uiState.value = _uiState.value.copy(
            isLoggedIn = false,
            user = null,
            selectedService = null,
            loginError = ""
        )
    }

    fun selectService(service: Service) {
        _uiState.value = _uiState.value.copy(
            selectedService = service
        )
    }
}