package com.example.sanityandroidclient.domain.usecase

import com.example.sanityandroidclient.domain.model.Store
import com.example.sanityandroidclient.domain.repository.StoreRepository
import javax.inject.Inject

class GetStoresUseCase @Inject constructor(
    private val repository: StoreRepository,
) {
    suspend operator fun invoke(): Result<List<Store>> = repository.getStores()
}

