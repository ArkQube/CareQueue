package com.example.carequeue.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.carequeue.data.ClinicDatabase
import com.example.carequeue.data.Patient
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PatientViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = ClinicDatabase.getDatabase(application).patientDao()

    val allPatients: StateFlow<List<Patient>> = dao.getAllPatients()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addPatient(name: String, age: Int, phone: String, visitType: String) {
        viewModelScope.launch {
            dao.insertPatient(
                Patient(
                    patientName = name.trim(),
                    age = age,
                    phone = phone.trim(),
                    visitType = visitType
                )
            )
        }
    }

    fun toggleStatus(patient: Patient) {
        viewModelScope.launch {
            val newStatus = if (patient.status == "Waiting") "Consulted" else "Waiting"
            dao.updatePatient(patient.copy(status = newStatus))
        }
    }

    fun deletePatient(patient: Patient) {
        viewModelScope.launch {
            dao.deletePatient(patient)
        }
    }
}
