package com.bzead.india.data

import android.net.Uri

/**
 * Builds the public, read-only URL for a product-type icon.
 * Existing icons are stored in R2 using category/subcategory/product-type paths.
 */
object ProductTypeIconUrl {
    private const val BASE_URL = "https://bzead-product-icons.noreply-soulmateapp.workers.dev/icons"

    fun build(mainCategory: String, subCategory: String, productType: String): String? {
        val sub = subCategory.trim()
        val type = productType.trim()
        if (sub.isEmpty() || type.isEmpty()) return null

        // Fashion Jewellery icons currently live under the Fashion root in R2,
        // although this subcategory is also listed under Jewellery & Luxury in Supabase.
        val iconMainCategory = if (sub.equals("Fashion Jewellery", ignoreCase = true)) {
            "Fashion"
        } else {
            mainCategory.trim()
        }
        if (iconMainCategory.isEmpty()) return null

        return "$BASE_URL/${Uri.encode(iconMainCategory)}/${Uri.encode(sub)}/${Uri.encode(type)}.webp?v=3"
    }
}
