package com.melora.folk.data

import android.content.Context
import com.melora.folk.model.UserPlaylist
import org.json.JSONArray
import org.json.JSONObject

class MeloraPreferences(context: Context) {

    private val prefs = context.getSharedPreferences("melora_folk_prefs", Context.MODE_PRIVATE)

    fun loadFavoriteTracks(): Set<String> =
        prefs.getStringSet(KEY_FAV_TRACKS, setOf("tr_kesariya", "tr_baul_river"))?.toSet() ?: emptySet()

    fun saveFavoriteTracks(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_FAV_TRACKS, ids).apply()
    }

    fun loadBookmarkedTraditions(): Set<String> =
        prefs.getStringSet(KEY_SAVED_TRADITIONS, setOf("trad_manganiyar"))?.toSet() ?: emptySet()

    fun saveBookmarkedTraditions(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_SAVED_TRADITIONS, ids).apply()
    }

    fun loadSavedFestivals(): Set<String> =
        prefs.getStringSet(KEY_SAVED_FESTIVALS, setOf("fest_navratri"))?.toSet() ?: emptySet()

    fun saveSavedFestivals(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_SAVED_FESTIVALS, ids).apply()
    }

    fun loadBestQuizScore(): Int = prefs.getInt(KEY_BEST_QUIZ, 0)

    fun saveBestQuizScore(score: Int) {
        if (score > loadBestQuizScore()) {
            prefs.edit().putInt(KEY_BEST_QUIZ, score).apply()
        }
    }

    fun loadPlaylists(): List<UserPlaylist> {
        val raw = prefs.getString(KEY_PLAYLISTS, null) ?: return defaultPlaylists()
        return try {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val trackArr = obj.optJSONArray("trackIds") ?: JSONArray()
                    val trackIds = buildList {
                        for (j in 0 until trackArr.length()) {
                            add(trackArr.getString(j))
                        }
                    }
                    add(
                        UserPlaylist(
                            id = obj.getString("id"),
                            name = obj.getString("name"),
                            description = obj.optString("description", ""),
                            trackIds = trackIds
                        )
                    )
                }
            }
        } catch (_: Exception) {
            defaultPlaylists()
        }
    }

    fun savePlaylists(playlists: List<UserPlaylist>) {
        val arr = JSONArray()
        playlists.forEach { pl ->
            val obj = JSONObject()
            obj.put("id", pl.id)
            obj.put("name", pl.name)
            obj.put("description", pl.description)
            val ids = JSONArray()
            pl.trackIds.forEach { ids.put(it) }
            obj.put("trackIds", ids)
            arr.put(obj)
        }
        prefs.edit().putString(KEY_PLAYLISTS, arr.toString()).apply()
    }

    private fun defaultPlaylists(): List<UserPlaylist> = listOf(
        UserPlaylist(
            id = "pl_twilight",
            name = "Twilight Courtyard",
            description = "Mystic strings and evening ragas from desert to river.",
            trackIds = listOf("tr_kesariya", "tr_baul_river", "tr_kerala_edakka")
        ),
        UserPlaylist(
            id = "pl_festive",
            name = "Festival Drums",
            description = "Energetic rhythms for Navratri, Bihu, and harvest nights.",
            trackIds = listOf("tr_garba_circle", "tr_bihu_spring", "tr_punjab_harvest")
        )
    )

    companion object {
        private const val KEY_FAV_TRACKS = "fav_tracks"
        private const val KEY_SAVED_TRADITIONS = "saved_traditions"
        private const val KEY_SAVED_FESTIVALS = "saved_festivals"
        private const val KEY_BEST_QUIZ = "best_quiz_score"
        private const val KEY_PLAYLISTS = "user_playlists"
    }
}
