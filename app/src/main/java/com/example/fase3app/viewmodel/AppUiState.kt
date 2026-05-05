package com.example.fase3app.viewmodel

import com.example.fase3app.model.*

data class AppUiState(
    val isLoggedIn: Boolean = false,
    val user: User? = null,
    val services: List<Service> = emptyList(),
    val phases: List<ProjectPhase> = emptyList(),
    val categories: List<Category> = emptyList(),
    val actions: List<ProjectAction> = emptyList(),
    val requirements: List<Requirement> = emptyList(),
    val clientProfile: ClientProfile? = null,
    val mission: String = "",
    val vision: String = "",
    val selectedService: Service? = null,
    val loginError: String = ""
)