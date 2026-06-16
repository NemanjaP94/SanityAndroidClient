package com.example.sanityandroidclient.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class SanityResponse<T>(
    val result: T,
)

