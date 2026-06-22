package com.example.sanityandroidclient.data.groq.dto

import com.example.sanityandroidclient.domain.model.DashboardCard
import kotlinx.serialization.Serializable

@Serializable
data class DashboardCardDto(
    val id: String,
    val cmsLabel: String? = null,
    val title: String? = null,
    val subtitle: String? = null,
    val imageUrl: String? = null,
)

fun DashboardCardDto.toDomain() = DashboardCard(
    id = id,
    title = title.orEmpty(),
    subtitle = subtitle.orEmpty(),
    imageUrl = imageUrl.orEmpty(),
)