package com.crabgrassbr.telacopy

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.crabgrassbr.telacopy.preferences.*
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.io.IOException

data class AppearanceState(
    val value: VisualPreferences? = null,
    val error: String? = null,
    val saving: Boolean = false
)

class AppViewModel(app: Application) : AndroidViewModel(app) {
    private val repository = PreferencesRepository(app.visualStore)
    private val mutable = MutableStateFlow(AppearanceState())
    val state = mutable.asStateFlow()
    private var reader: Job? = null
    private var pending: VisualPreferences? = null

    init { read() }

    private fun read() {
        reader?.cancel()
        reader = viewModelScope.launch {
            try {
                repository.values.collect { value -> mutable.update { it.copy(value = value) } }
            } catch (e: IOException) {
                mutable.value = AppearanceState(error = "Não foi possível ler a aparência.")
            }
        }
    }

    fun retry() {
        val last = pending
        if (last != null && mutable.value.value != null) save(last)
        else {
            mutable.value = AppearanceState()
            read()
        }
    }

    fun save(value: VisualPreferences) {
        if (mutable.value.saving) return
        pending = value
        mutable.update { it.copy(saving = true, error = null) }
        viewModelScope.launch {
            try {
                repository.save(value)
                pending = null
                mutable.update { it.copy(value = value, saving = false) }
            } catch (e: IOException) {
                mutable.update { it.copy(error = "Não foi possível salvar a aparência.", saving = false) }
            }
        }
    }
}
