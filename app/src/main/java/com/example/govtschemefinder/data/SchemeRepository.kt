package com.example.govtschemefinder.data

import com.example.govtschemefinder.model.GovtScheme

object SchemeRepository {

    private val schemes = listOf(
        GovtScheme(
            title = "PM Kisan Samman Nidhi",
            category = "farmer",
            description = "Provides ₹6000 per year to eligible farmers."
        ),
        GovtScheme(
            title = "PM Fasal Bima Yojana",
            category = "farmer",
            description = "Crop insurance scheme for farmers."
        ),
        GovtScheme(
            title = "Ayushman Bharat",
            category = "health",
            description = "Health insurance coverage up to ₹5 lakh."
        ),
        GovtScheme(
            title = "PM Awas Yojana",
            category = "housing",
            description = "Affordable housing for economically weaker sections."
        )
    )

    fun search(query: String): List<GovtScheme> {
        val lower = query.lowercase()

        return schemes.filter {
            it.category in lower || it.title.lowercase() in lower
        }
    }
}