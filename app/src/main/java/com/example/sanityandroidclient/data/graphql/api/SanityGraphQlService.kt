package com.example.sanityandroidclient.data.graphql.api

import com.example.sanityandroidclient.data.SanityConfig
import com.example.sanityandroidclient.data.graphql.dto.GraphQlRequest
import com.example.sanityandroidclient.data.graphql.dto.GraphQlResponse
import com.example.sanityandroidclient.data.graphql.dto.StoresGraphQlData
import retrofit2.http.Body
import retrofit2.http.POST

interface SanityGraphQlService {

    @POST(SanityConfig.GRAPHQL_PATH)
    suspend fun queryStores(
        @Body request: GraphQlRequest,
    ): GraphQlResponse<StoresGraphQlData>
}