package com.example.sanityandroidclient.data.repository

import com.example.sanityandroidclient.data.remote.api.SanityService
import com.example.sanityandroidclient.data.remote.dto.toDomain
import com.example.sanityandroidclient.data.remote.query.SanityQueries
import com.example.sanityandroidclient.domain.model.Store
import com.example.sanityandroidclient.domain.repository.StoreRepository
import javax.inject.Inject

class StoreRepositoryImpl @Inject constructor(
    private val sanityService: SanityService,
) : StoreRepository {

    override suspend fun getStores(): Result<List<Store>> = runCatching {
        sanityService.queryStores(query = SanityQueries.STORES)
            .result.map { storeDto ->
                storeDto.toDomain()
            }
    }
}