package com.example.carequeue.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.carequeue.viewmodel.PatientViewModel

@Composable
fun RegisterPatientScreen(
    viewModel: PatientViewModel,
    onSaved: () -> Unit
) {
    val context = LocalContext.current
    val visitTypes = listOf("General", "Emergency", "Follow-up")

    var name by remember { mutableStateOf("") }
    var ageText by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var visitType by remember { mutableStateOf("General") }
    var showErrors by remember { mutableStateOf(false) }

    val nameValid = name.trim().length >= 3
    val ageNum = ageText.toIntOrNull()
    val ageValid = ageNum != null && ageNum > 0
    val phoneValid = phone.trim().length == 10 && phone.trim().all { it.isDigit() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "Register Patient",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Patient Name") },
            isError = showErrors && !nameValid,
            supportingText = {
                if (showErrors && !nameValid) Text("Enter at least 3 characters")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = ageText,
            onValueChange = { ageText = it },
            label = { Text("Age") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = showErrors && !ageValid,
            supportingText = {
                if (showErrors && !ageValid) Text("Enter a valid age > 0")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone (10 digits)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            isError = showErrors && !phoneValid,
            supportingText = {
                if (showErrors && !phoneValid) Text("Enter a 10-digit phone number")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Text("Visit Type", style = MaterialTheme.typography.titleMedium)
        visitTypes.forEach { option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = (visitType == option),
                        onClick = { visitType = option },
                        role = Role.RadioButton
                    )
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (visitType == option),
                    onClick = null
                )
                Text(text = option, modifier = Modifier.padding(start = 8.dp))
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = {
                    name = ""
                    ageText = ""
                    phone = ""
                    visitType = "General"
                    showErrors = false
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Reset")
            }

            Button(
                onClick = {
                    showErrors = true
                    if (nameValid && ageValid && phoneValid) {
                        viewModel.addPatient(name, ageNum!!, phone, visitType)
                        Toast.makeText(context, "Patient saved", Toast.LENGTH_SHORT).show()
                        name = ""
                        ageText = ""
                        phone = ""
                        visitType = "General"
                        showErrors = false
                        onSaved()
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Save Patient")
            }
        }
    }
}
