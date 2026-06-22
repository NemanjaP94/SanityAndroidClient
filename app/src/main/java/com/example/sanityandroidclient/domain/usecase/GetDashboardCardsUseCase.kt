package com.example.sanityandroidclient.domain.usecase

import com.example.sanityandroidclient.domain.model.DashboardCard
import com.example.sanityandroidclient.domain.repository.StoreRepository
import javax.inject.Inject

class GetDashboardCardsUseCase @Inject constructor(
    private val repository: StoreRepository,
) {
    suspend operator fun invoke(): Result<List<DashboardCard>> = repository.getDashboardCards()
}