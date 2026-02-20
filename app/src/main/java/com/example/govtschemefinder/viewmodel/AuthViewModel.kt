package com.example.govtschemefinder.viewmodel

import android.app.Activity
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import java.util.concurrent.TimeUnit
import androidx.compose.runtime.mutableStateOf

class AuthViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()

    // UI state
    val isLoading = mutableStateOf(false)
    val errorMessage = mutableStateOf<String?>(null)
    val otpSent = mutableStateOf(false)
    val isOtpVerified = mutableStateOf(false)
    private var verificationId: String? = null

    fun sendOtp(phone: String, activity: Activity) {
        isLoading.value = true
        errorMessage.value = null

        val options = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber(phone)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)
            .build()

        PhoneAuthProvider.verifyPhoneNumber(options)
    }
    fun resetOtpSession() {
        verificationId = null
        otpSent.value = false
        isOtpVerified.value = false
        errorMessage.value = null
    }

    fun verifyOtp(code: String) {
        errorMessage.value = "Verifying OTP..."
        val verId = verificationId
        if (verId == null) {
            errorMessage.value = "OTP session expired. Please request OTP again."
            return
        }

        isLoading.value = true
        errorMessage.value = null

        val credential = PhoneAuthProvider.getCredential(verId, code)

        auth.signInWithCredential(credential)
            .addOnCompleteListener { task ->
                isLoading.value = false
                if (task.isSuccessful) {
                    isOtpVerified.value = true
                } else {
                    errorMessage.value = "Invalid OTP. Please try again."
                }
            }
    }

    private val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

        override fun onVerificationCompleted(credential: PhoneAuthCredential) {
            // Auto verification (rare)
        }

        override fun onVerificationFailed(e: FirebaseException) {
            isLoading.value = false
            errorMessage.value = e.message
        }

        override fun onCodeSent(
            verId: String,
            token: PhoneAuthProvider.ForceResendingToken
        ) {
            isLoading.value = false
            verificationId = verId
            otpSent.value = true
            errorMessage.value = "OTP sent successfully"
        }
    }
}