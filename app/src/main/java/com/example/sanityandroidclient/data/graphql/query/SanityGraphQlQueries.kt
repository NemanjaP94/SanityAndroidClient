package com.example.sanityandroidclient.data.graphql.query

// GraphQL queries for Sanity API

object SanityGraphQlQueries {
    const val STORES = """
        query Stores {
          allStore {
            id: _id
            name
            address
            city
          }
        }
    """
}

