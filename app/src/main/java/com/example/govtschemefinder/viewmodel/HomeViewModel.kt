package com.example.govtschemefinder.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.govtschemefinder.data.SchemeRepository
import com.example.govtschemefinder.model.GovtScheme

class HomeViewModel : ViewModel() {

    val query = mutableStateOf("")
    val results = mutableStateOf<List<GovtScheme>>(emptyList())
    val politeMessage = mutableStateOf<String?>(null)

    fun onQueryChange(newQuery: String) {
        query.value = newQuery
    }

    fun onSearch() {
        val input = query.value.trim()

        if (input.isEmpty()) {
            results.value = emptyList()
            politeMessage.value =
                "Please enter something related to government schemes."
            return
        }

        val schemes = SchemeRepository.search(input)

        if (schemes.isEmpty()) {
            results.value = emptyList()
            politeMessage.value =
                "I can help only with government schemes. Please search related to welfare schemes."
        } else {
            politeMessage.value = null
            results.value = schemes
        }
    }
}