package com.example.sanityandroidclient.data.remote.dto

import com.example.sanityandroidclient.domain.model.Store
import kotlinx.serialization.Serializable

@Serializable
data class StoreDto(
    val id: String,
    val name: String? = null,
    val address: String? = null,
    val city: String? = null,
)

fun StoreDto.toDomain() = Store(
    id = id,
    name = name.orEmpty(),
    address = address.orEmpty(),
    city = city.orEmpty(),
)

