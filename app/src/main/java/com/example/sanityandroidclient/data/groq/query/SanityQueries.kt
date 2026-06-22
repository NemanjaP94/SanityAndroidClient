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

    const val DASHBOARD_CARDS = """
        *[_type == "dashboardCard"] {
          "id": _id,
          cmsLabel,
          title,
          subtitle,
          "imageUrl": image.asset->url
        }
    """
}

