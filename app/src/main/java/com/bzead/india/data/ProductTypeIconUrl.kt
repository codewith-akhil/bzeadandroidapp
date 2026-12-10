package com.bzead.india.data

import android.net.Uri

/**
 * Builds the public, read-only URL for a product-type icon.
 * Product-type icons are stored as flat WebP files in R2 under bzeadicons1/.
 */
object ProductTypeIconUrl {
    private const val BASE_URL = "https://bzead-product-icons.noreply-soulmateapp.workers.dev/icons"

    fun build(mainCategory: String, subCategory: String, productType: String): String? {
        val type = productType.trim()
        if (type.isEmpty()) return null

        return "$BASE_URL/${Uri.encode(type)}.webp?v=2"
    }
}
