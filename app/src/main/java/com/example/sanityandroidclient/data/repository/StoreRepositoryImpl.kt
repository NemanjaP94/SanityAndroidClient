package com.example.sanityandroidclient.data.repository

import com.example.sanityandroidclient.data.SanityConfig
import com.example.sanityandroidclient.data.graphql.api.SanityGraphQlService
import com.example.sanityandroidclient.data.graphql.dto.GraphQlRequest
import com.example.sanityandroidclient.data.graphql.query.SanityGraphQlQueries
import com.example.sanityandroidclient.data.groq.api.SanityService
import com.example.sanityandroidclient.data.groq.dto.toDomain
import com.example.sanityandroidclient.data.toDomain
import com.example.sanityandroidclient.data.groq.query.SanityQueries
import com.example.sanityandroidclient.domain.model.DashboardCard
import com.example.sanityandroidclient.domain.model.Store
import com.example.sanityandroidclient.domain.repository.StoreRepository
import javax.inject.Inject

class StoreRepositoryImpl @Inject constructor(
    private val sanityService: SanityService,
    private val sanityGraphQlService: SanityGraphQlService,
) : StoreRepository {

    // GROQ example
    override suspend fun getStores(): Result<List<Store>> = runCatching {
        sanityService.queryStores(query = SanityQueries.STORES)
            .result.map { storeDto ->
                storeDto.toDomain()
            }
    }

    override suspend fun getDashboardCards(): Result<List<DashboardCard>> = runCatching {
        sanityService.queryDashboardCards(
            query = SanityQueries.DASHBOARD_CARDS,
        ).result.map { it.toDomain() }
    }

    // GraphQL example
    override suspend fun getStoresGraphQl(): Result<List<Store>> = runCatching {
        val response = sanityGraphQlService.queryStores(
            request = GraphQlRequest(
                query = SanityGraphQlQueries.STORES,
            ),
        )
        response.data
            ?.allStore
            .orEmpty()
            .map { storeDto ->
                storeDto.toDomain()
            }
    }
}