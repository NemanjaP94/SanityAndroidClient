package com.example.sanityandroidclient.data

object SanityConfig {
    const val PROJECT_ID = "hrq6094d"

    const val PROJECT_ID_2 = "ouubg5v4"
    const val DATASET = "production"
    const val API_VERSION = "2025-02-19"
    const val BASE_URL = "https://$PROJECT_ID.apicdn.sanity.io/"

    const val GROQ_QUERY_PATH =
        "https://$PROJECT_ID.apicdn.sanity.io/v$API_VERSION/data/query/$DATASET"

    const val DASHBOARD_URL =
        "https://$PROJECT_ID_2.apicdn.sanity.io/v$API_VERSION/data/query/$DATASET"

    const val GRAPHQL_PATH = "v$API_VERSION/graphql/$DATASET/default"

}