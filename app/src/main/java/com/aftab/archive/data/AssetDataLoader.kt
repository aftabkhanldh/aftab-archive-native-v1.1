package com.aftab.archive.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object AssetDataLoader {
    fun loadEssays(context: Context): List<Essay> {
        return runCatching {
            val raw = context.assets.open("essays_data.json").bufferedReader().use { it.readText() }
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        Essay(
                            id = o.safeStr("id"),
                            titleEn = o.safeStr("titleEn"),
                            titleHi = o.safeStr("titleHi"),
                            category = o.safeStr("category"),
                            status = o.safeStr("status", "Personal perspective"),
                            author = o.safeStr("author", "Aftab Khan"),
                            date = o.safeStr("date"),
                            readTimeEn = o.safeStr("readTimeEn", "5 min read"),
                            readTimeHi = o.safeStr("readTimeHi", "5 मिनट"),
                            summaryEn = o.safeStr("summaryEn"),
                            summaryHi = o.safeStr("summaryHi"),
                            references = o.safeStr("references"),
                            bodyEn = o.safeStr("bodyEn"),
                            bodyHi = o.safeStr("bodyHi"),
                            isUniversal = o.optBoolean("isUniversal", false),
                            aiApproved = !o.has("aiApproved") || o.optBoolean("aiApproved", true),
                            isFromCloud = false
                        )
                    )
                }
            }
        }.getOrElse {
            StarterData.fallbackEssays
        }
    }

    fun loadGallery(context: Context): List<GalleryArtifact> {
        return runCatching {
            val raw = context.assets.open("gallery_data.json").bufferedReader().use { it.readText() }
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        GalleryArtifact(
                            id = o.safeStr("id"),
                            titleEn = o.safeStr("titleEn"),
                            titleHi = o.safeStr("titleHi"),
                            category = o.safeStr("category", "Cosmology"),
                            descEn = o.safeStr("descEn"),
                            descHi = o.safeStr("descHi"),
                            factEn = o.safeStr("factEn"),
                            factHi = o.safeStr("factHi"),
                            credit = o.safeStr("credit", "The Aftab Archive"),
                            imageUrl = o.safeStr("imageUrl").takeIf { it.isNotBlank() },
                            artType = o.safeStr("artType", "deepfield"),
                            isFromCloud = false
                        )
                    )
                }
            }
        }.getOrElse {
            StarterData.fallbackGallery
        }
    }

    private fun JSONObject.safeStr(key: String, fallback: String = ""): String {
        return if (!has(key) || isNull(key)) fallback else optString(key, fallback)
    }
}
