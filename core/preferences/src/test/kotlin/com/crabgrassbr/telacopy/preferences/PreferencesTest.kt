package com.crabgrassbr.telacopy.preferences

import androidx.datastore.preferences.core.*
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class PreferencesTest {
    @get:Rule val folder = TemporaryFolder()

    @Test fun defaultsAndRoundTrip() = runTest {
        val store = PreferenceDataStoreFactory.create(scope = backgroundScope) {
            folder.root.resolve("visual.preferences_pb")
        }
        val repository = PreferencesRepository(store)
        assertEquals(VisualPreferences(), repository.values.first())
        for (theme in Theme.entries) for (profile in Profile.entries) {
            val choice = VisualPreferences(theme, profile, true)
            repository.save(choice)
            assertEquals(choice, PreferencesRepository(store).values.first())
        }
        store.edit { it[stringPreferencesKey("visual_theme")] = "unknown" }
        assertEquals(Theme.CRIMSON_AMOLED, repository.values.first().theme)
    }
}
