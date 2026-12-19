package io.github.evgenark.estimate.feature.catalog

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.evgenark.estimate.data.catalog.CatalogDeleteResult
import io.github.evgenark.estimate.data.catalog.CatalogItemInput
import io.github.evgenark.estimate.data.catalog.CatalogRepository
import io.github.evgenark.estimate.data.catalog.CatalogSaveResult
import io.github.evgenark.estimate.domain.catalog.CatalogItem
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

data class CatalogUiState(
    val items: List<CatalogItem> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = true,
    val isSaving: Boolean = false,
    val isDeleting: Boolean = false
)

sealed interface CatalogUiEvent {

    data class SaveSuccess(
        val id: Long
    ) : CatalogUiEvent

    data class SaveError(
        val result: CatalogSaveResult
    ) : CatalogUiEvent

    data class DeleteSuccess(
        val id: Long
    ) : CatalogUiEvent

    data class DeleteError(
        val result: CatalogDeleteResult
    ) : CatalogUiEvent

    data object TechnicalError : CatalogUiEvent
}

class CatalogViewModel(
    private val repository: CatalogRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CatalogUiState())
    val uiState: StateFlow<CatalogUiState> = _uiState.asStateFlow()

    init {
        observeCatalog()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun observeCatalog() {
        viewModelScope.launch {
            _uiState
                .map { it.searchQuery }
                .distinctUntilChanged()
                .flatMapLatest { query ->
                    repository.searchCatalog(query)
                }
                .collect { items ->
                    _uiState.value = _uiState.value.copy(
                        items = items,
                        isLoading = false
                    )
                }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.value = _uiState.value.copy(
            searchQuery = query
        )
    }

    private val eventChannel = Channel<CatalogUiEvent>(Channel.BUFFERED)

    val events = eventChannel.receiveAsFlow()

    fun saveCatalogItem(input: CatalogItemInput) {
        if (_uiState.value.isSaving) return

        _uiState.value = _uiState.value.copy(isSaving = true)

        viewModelScope.launch {
            try {
                when (val result = repository.saveCatalogItem(input)) {
                    is CatalogSaveResult.Success -> {
                        eventChannel.send(CatalogUiEvent.SaveSuccess(result.id))
                    }

                    else -> {
                        eventChannel.send(CatalogUiEvent.SaveError(result))
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("CatalogViewModel", "Failed to save catalog item", e)
                eventChannel.send(CatalogUiEvent.TechnicalError)
            } finally {
                _uiState.value = _uiState.value.copy(isSaving = false)
            }
        }
    }

    fun deleteCatalogItem(id: Long) {
        if (_uiState.value.isDeleting) return

        _uiState.value = _uiState.value.copy(isDeleting = true)

        viewModelScope.launch {
            try {
                when (val result = repository.deleteCatalogItem(id)) {
                    CatalogDeleteResult.Success -> {
                        eventChannel.send(CatalogUiEvent.DeleteSuccess(id))
                    }

                    else -> {
                        eventChannel.send(CatalogUiEvent.DeleteError(result))
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("CatalogViewModel", "Failed to delete catalog item", e)
                eventChannel.send(CatalogUiEvent.TechnicalError)
            } finally {
                _uiState.value = _uiState.value.copy(isDeleting = false)
            }
        }
    }
}
