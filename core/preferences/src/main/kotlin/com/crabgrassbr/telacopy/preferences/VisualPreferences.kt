package com.crabgrassbr.telacopy.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

enum class Theme(val title: String) {
    CRIMSON_AMOLED("Crimson AMOLED"), CRIMSON_GRAPHITE("Crimson Graphite"),
    GHOST("Ghost Protocol"), TERMINAL("Terminal Classic")
}
enum class Profile(val title: String) { ECO("Eco"), BALANCED("Balanced"), IMMERSIVE("Immersive") }

data class VisualPreferences(
    val theme: Theme = Theme.CRIMSON_AMOLED,
    val profile: Profile = Profile.BALANCED,
    val reduced: Boolean = false
)

val Context.visualStore by preferencesDataStore("appearance")

class PreferencesRepository(private val store: DataStore<Preferences>) {
    private val theme = stringPreferencesKey("visual_theme")
    private val profile = stringPreferencesKey("visual_profile")
    private val reduced = booleanPreferencesKey("reduced_motion")

    val values: Flow<VisualPreferences> = store.data.map { data ->
        VisualPreferences(
            Theme.entries.find { it.name == data[theme] } ?: Theme.CRIMSON_AMOLED,
            Profile.entries.find { it.name == data[profile] } ?: Profile.BALANCED,
            data[reduced] ?: false
        )
    }

    suspend fun save(value: VisualPreferences) {
        store.edit {
            it[theme] = value.theme.name
            it[profile] = value.profile.name
            it[reduced] = value.reduced
        }
    }
}
