package com.example.carequeue.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class NavRoutes {
    @Serializable
    data object Queue : NavRoutes()

    @Serializable
    data object Register : NavRoutes()

    @Serializable
    data class PatientDetail(val patientId: Int) : NavRoutes()
}
