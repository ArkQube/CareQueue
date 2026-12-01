package com.example.carequeue.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.carequeue.viewmodel.PatientViewModel

@Composable
fun PatientDetailScreen(
    patientId: Int,
    viewModel: PatientViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val patients by viewModel.allPatients.collectAsState()
    val patient = patients.find { it.id == patientId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Patient Details",
            style = MaterialTheme.typography.headlineSmall
        )

        if (patient == null) {
            Text("Patient not found.")
            OutlinedButton(onClick = onBack) {
                Text("Back")
            }
            return
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text("ID: ${patient.id}")
                Text("Name: ${patient.patientName}", style = MaterialTheme.typography.titleMedium)
                Text("Age: ${patient.age}")
                Text("Phone: ${patient.phone}")
                Text("Visit Type: ${patient.visitType}")
                Text("Status: ${patient.status}")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                viewModel.toggleStatus(patient)
                Toast.makeText(context, "Status updated", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            val nextLabel = if (patient.status == "Waiting") "Mark as Consulted" else "Mark as Waiting"
            Text(nextLabel)
        }

        Button(
            onClick = {
                viewModel.deletePatient(patient)
                Toast.makeText(context, "Record deleted", Toast.LENGTH_SHORT).show()
                onBack()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Delete Record")
        }

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
