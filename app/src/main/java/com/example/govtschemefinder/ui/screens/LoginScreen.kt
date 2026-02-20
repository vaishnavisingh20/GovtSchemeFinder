package com.example.govtschemefinder.ui.screens

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.govtschemefinder.viewmodel.AuthViewModel

@Composable
fun LoginScreen(
    onOtpSent: () -> Unit,
    authViewModel: AuthViewModel
) {
    var phone by remember { mutableStateOf("") }
    val activity = LocalActivity.current

    // ✅ Correct navigation trigger
    LaunchedEffect(authViewModel.otpSent.value) {
        if (authViewModel.otpSent.value) {
            onOtpSent()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text("Login with Mobile", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("10-digit Mobile Number") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (authViewModel.isLoading.value) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = {
                    if (phone.length == 10 && activity != null) {
                        authViewModel.sendOtp("+91$phone", activity)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Send OTP")
            }
        }

        authViewModel.errorMessage.value?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.error)
        }
    }
}