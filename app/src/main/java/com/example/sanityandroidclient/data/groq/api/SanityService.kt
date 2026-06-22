package com.example.sanityandroidclient.data.groq.api

import com.example.sanityandroidclient.data.SanityConfig
import com.example.sanityandroidclient.data.groq.dto.SanityResponse
import com.example.sanityandroidclient.data.StoreDto
import com.example.sanityandroidclient.data.groq.dto.DashboardCardDto
import retrofit2.http.GET
import retrofit2.http.Query

interface SanityService {

    @GET(SanityConfig.GROQ_QUERY_PATH)
    suspend fun queryStores(
        @Query("query") query: String,
    ): SanityResponse<List<StoreDto>>

    @GET(SanityConfig.DASHBOARD_URL)
    suspend fun queryDashboardCards(
        @Query("query") query: String,
    ): SanityResponse<List<DashboardCardDto>>
}

