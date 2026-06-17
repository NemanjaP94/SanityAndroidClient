package com.example.sanityandroidclient.data.groq.query

// GROQ queries for Sanity API
object SanityQueries {
    const val STORES = """
        *[_type == "store"] {
          "id": _id,
          name,
          address,
          city
        }
    """
}

