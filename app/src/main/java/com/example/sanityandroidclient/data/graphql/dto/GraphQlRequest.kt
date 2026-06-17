package com.example.sanityandroidclient.data.graphql.dto

import kotlinx.serialization.Serializable

@Serializable
data class GraphQlRequest(
    val query: String,
)