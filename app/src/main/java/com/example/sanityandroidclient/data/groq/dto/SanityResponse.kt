package com.example.sanityandroidclient.data.groq.dto

import kotlinx.serialization.Serializable

@Serializable
data class SanityResponse<T>(
    val result: T,
)

