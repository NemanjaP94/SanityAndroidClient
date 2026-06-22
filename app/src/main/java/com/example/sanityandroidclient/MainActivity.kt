package com.example.sanityandroidclient

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.sanityandroidclient.ui.dashboard.DashboardCardsView
import com.example.sanityandroidclient.ui.theme.SanityAndroidClientTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SanityAndroidClientTheme {
                DashboardCardsView() // Replace with StoreListScreen for example 2
            }
        }
    }
}

