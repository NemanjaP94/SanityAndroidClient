package com.example.sanityandroidclient.data.graphql.dto

import kotlinx.serialization.Serializable


@Serializable
data class GraphQlResponse<T>(
    val data: T? = null,
    val errors: List<GraphQlErrorDto>? = null,
)

@Serializable
data class GraphQlErrorDto(
    val message: String,
)