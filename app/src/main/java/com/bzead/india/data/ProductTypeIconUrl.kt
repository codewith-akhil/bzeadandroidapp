package com.bzead.india.data

import android.net.Uri

/**
 * Builds the public, read-only URL for a product-type icon.
 * Icons are currently published in R2 for Electronics and Fashion.
 */
object ProductTypeIconUrl {
    private const val BASE_URL = "https://bzead-product-icons.noreply-soulmateapp.workers.dev/icons"

    fun build(mainCategory: String, subCategory: String, productType: String): String? {
        val main = mainCategory.trim()
        val sub = subCategory.trim()
        val type = productType.trim()
        if (main !in setOf("Electronics", "Fashion") || sub.isEmpty() || type.isEmpty()) return null

        return "$BASE_URL/${Uri.encode(main)}/${Uri.encode(sub)}/${Uri.encode(type)}.webp?v=1"
    }
}
