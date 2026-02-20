package com.example.govtschemefinder.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.govtschemefinder.viewmodel.AuthViewModel

@Composable
fun OtpScreen(
    onOtpVerified: () -> Unit,      // → Home
    onGoBackToLogin: () -> Unit,    // → Login (Resend OTP)
    authViewModel: AuthViewModel
) {
    var otp by remember { mutableStateOf("") }

    // ✅ Navigate to Home ONLY when OTP is verified
    LaunchedEffect(authViewModel.isOtpVerified.value) {
        if (authViewModel.isOtpVerified.value) {
            onOtpVerified()
            authViewModel.isOtpVerified.value = false // 🔥 reset after navigation
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Enter OTP",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = otp,
            onValueChange = { otp = it },
            label = { Text("6-digit OTP") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (authViewModel.isLoading.value) {
            CircularProgressIndicator()
        } else {

            // ✅ Verify OTP button
            Button(
                onClick = {
                    val cleanedOtp = otp.trim()
                    if (cleanedOtp.length == 6 && authViewModel.otpSent.value) {
                        authViewModel.verifyOtp(cleanedOtp)
                    } else {
                        authViewModel.errorMessage.value =
                            "Please request OTP again"
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Verify OTP")
            }

            // ✅ Resend OTP → go back to Login
            TextButton(
                onClick = {
                    authViewModel.resetOtpSession()
                    onGoBackToLogin()
                }
            ) {
                Text("Resend OTP")
            }
        }

        authViewModel.errorMessage.value?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.error)
        }
    }
}