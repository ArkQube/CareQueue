package com.example.carequeue.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patient_table")
data class Patient(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val patientName: String,
    val age: Int,
    val phone: String,
    val visitType: String, // General, Emergency, Follow-up
    val status: String = "Waiting" // Waiting, Consulted
)
