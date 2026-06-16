package com.example.sanityandroidclient.data.remote.api

import com.example.sanityandroidclient.data.remote.SanityConfig
import com.example.sanityandroidclient.data.remote.dto.SanityResponse
import com.example.sanityandroidclient.data.remote.dto.StoreDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface SanityService {

    @GET(SanityConfig.QUERY_PATH)
    suspend fun queryStores(
        @Query("query") query: String,
    ): SanityResponse<List<StoreDto>>
}

