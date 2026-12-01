package com.example.carequeue.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.carequeue.viewmodel.PatientViewModel

@Composable
fun QueueListScreen(
    viewModel: PatientViewModel,
    onPatientClick: (Int) -> Unit
) {
    val patients by viewModel.allPatients.collectAsState()
    val waitingCount = patients.count { it.status == "Waiting" }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Patient Queue",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Total Patients: ${patients.size}")
                Text("Waiting: $waitingCount")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (patients.isEmpty()) {
            Text("No patients in queue yet.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(patients, key = { it.id }) { patient ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onPatientClick(patient.id) }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = patient.patientName,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text("Age: ${patient.age} | Visit: ${patient.visitType}")
                            Text("Status: ${patient.status}")
                        }
                    }
                }
            }
        }
    }
}
