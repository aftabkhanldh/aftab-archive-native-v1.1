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
                            category = o.safeStr("category"),
                            status = o.safeStr("status", "Personal perspective"),
                            author = o.safeStr("author", "Aftab Khan"),
                            date = o.safeStr("date"),
                            readTime = o.safeStr("readTime", "5 min read"),
                            references = o.safeStr("references"),
                            credit = o.safeStr("credit"),
                            titleDefault = o.safeStr("titleDefault"),
                            summaryDefault = o.safeStr("summaryDefault"),
                            bodyDefault = o.safeStr("bodyDefault"),
                            titleEn = o.safeStr("titleEn"),
                            summaryEn = o.safeStr("summaryEn"),
                            bodyEn = o.safeStr("bodyEn"),
                            titleHi = o.safeStr("titleHi"),
                            summaryHi = o.safeStr("summaryHi"),
                            bodyHi = o.safeStr("bodyHi"),
                            isUniversal = o.optBoolean("isUniversal", false),
                            aiApproved = !o.has("aiApproved") || o.optBoolean("aiApproved", true),
                            isFromCloud = false
                        )
                    )
                }
            }
        }.getOrElse {
            emptyList()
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
                            category = o.safeStr("category", "Cosmology"),
                            credit = o.safeStr("credit", "The Aftab Archive"),
                            imageUrl = o.safeStr("imageUrl").takeIf { it.isNotBlank() },
                            artType = o.safeStr("artType", "deepfield"),
                            titleDefault = o.safeStr("titleDefault"),
                            descDefault = o.safeStr("descDefault"),
                            factDefault = o.safeStr("factDefault"),
                            titleEn = o.safeStr("titleEn"),
                            descEn = o.safeStr("descEn"),
                            factEn = o.safeStr("factEn"),
                            titleHi = o.safeStr("titleHi"),
                            descHi = o.safeStr("descHi"),
                            factHi = o.safeStr("factHi"),
                            isFromCloud = false
                        )
                    )
                }
            }
        }.getOrElse {
            emptyList()
        }
    }

    private fun JSONObject.safeStr(key: String, fallback: String = ""): String {
        return if (!has(key) || isNull(key)) fallback else optString(key, fallback)
    }
}
