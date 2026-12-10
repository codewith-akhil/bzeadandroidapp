# BZEAD Product-Type Icon Worker

- Worker name: `bzead-product-icons`
- Public endpoint: `https://bzead-product-icons.noreply-soulmateapp.workers.dev`
- Private R2 binding: `ICONS_BUCKET` -> `icons-gallery-library`
- Route: `GET /icons/{main-category}/{subcategory}/{product-type}.webp`
- The Worker serves only WebP GET/HEAD requests and never exposes R2 listing, writes, deletes, or credentials.
- It tries the exact R2 key first, then uses a generated main-category/product-type lookup for existing folder-name mismatches.
- Successful images are marked immutable for one year. Bump the Android URL query version when replacing icon content.

The lookup map is generated from the current R2 inventory. When adding product-type icons under new names, update the map and redeploy the Worker. Existing objects can be replaced in place without changing Android code.
