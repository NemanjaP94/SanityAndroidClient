package com.example.sanityandroidclient.domain.repository

import com.example.sanityandroidclient.domain.model.DashboardCard
import com.example.sanityandroidclient.domain.model.Store

interface StoreRepository {
    suspend fun getStores(): Result<List<Store>>

    suspend fun getDashboardCards(): Result<List<DashboardCard>>

    suspend fun getStoresGraphQl(): Result<List<Store>>
}

