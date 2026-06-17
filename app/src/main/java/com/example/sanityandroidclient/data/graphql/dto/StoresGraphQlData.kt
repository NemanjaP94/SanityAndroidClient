package com.example.sanityandroidclient.data.graphql.dto

import com.example.sanityandroidclient.data.StoreDto
import kotlinx.serialization.Serializable

@Serializable
data class StoresGraphQlData(
    val allStore: List<StoreDto> = emptyList(),
)