package org.delcom.pam_p4_ifs23034.ui.viewmodels

import androidx.annotation.Keep
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23034.network.spices.data.ResponseSpiceData
import org.delcom.pam_p4_ifs23034.network.spices.service.ISpiceRepository
import javax.inject.Inject

sealed interface SpicesUIState {
    data class Success(val data: List<ResponseSpiceData>) : SpicesUIState
    data class Error(val message: String) : SpicesUIState
    object Loading : SpicesUIState
}

sealed interface SpiceUIState {
    data class Success(val data: ResponseSpiceData) : SpiceUIState
    data class Error(val message: String) : SpiceUIState
    object Loading : SpiceUIState
}

sealed interface SpiceActionUIState {
    data class Success(val message: String) : SpiceActionUIState
    data class Error(val message: String) : SpiceActionUIState
    object Loading : SpiceActionUIState
}

data class UIStateSpice(
    val spices: SpicesUIState = SpicesUIState.Loading,
    var spice: SpiceUIState = SpiceUIState.Loading,
    var spiceAction: SpiceActionUIState = SpiceActionUIState.Loading
)

@HiltViewModel
@Keep
class SpiceViewModel @Inject constructor(
    private val repository: ISpiceRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(UIStateSpice())
    val uiState = _uiState.asStateFlow()

    fun getAllSpices(search: String? = null) {
        viewModelScope.launch {
            _uiState.update { it.copy(spices = SpicesUIState.Loading) }
            _uiState.update { state ->
                val result = runCatching { repository.getAllSpices(search) }.fold(
                    onSuccess = {
                        if (it.status == "success") SpicesUIState.Success(it.data!!.spices)
                        else SpicesUIState.Error(it.message)
                    },
                    onFailure = { SpicesUIState.Error(it.message ?: "Unknown error") }
                )
                state.copy(spices = result)
            }
        }
    }

    fun postSpice(nama: RequestBody, jenis: RequestBody, file: MultipartBody.Part) {
        viewModelScope.launch {
            _uiState.update { it.copy(spiceAction = SpiceActionUIState.Loading) }
            _uiState.update { state ->
                val result = runCatching { repository.postSpice(nama, jenis, file) }.fold(
                    onSuccess = {
                        if (it.status == "success") SpiceActionUIState.Success(it.data!!.spiceId)
                        else SpiceActionUIState.Error(it.message)
                    },
                    onFailure = { SpiceActionUIState.Error(it.message ?: "Unknown error") }
                )
                state.copy(spiceAction = result)
            }
        }
    }

    fun getSpiceById(spiceId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(spice = SpiceUIState.Loading) }
            _uiState.update { state ->
                val result = runCatching { repository.getSpiceById(spiceId) }.fold(
                    onSuccess = {
                        if (it.status == "success") SpiceUIState.Success(it.data!!.spice)
                        else SpiceUIState.Error(it.message)
                    },
                    onFailure = { SpiceUIState.Error(it.message ?: "Unknown error") }
                )
                state.copy(spice = result)
            }
        }
    }

    fun putSpice(spiceId: String, nama: RequestBody, jenis: RequestBody, file: MultipartBody.Part?) {
        viewModelScope.launch {
            _uiState.update { it.copy(spiceAction = SpiceActionUIState.Loading) }
            _uiState.update { state ->
                val result = runCatching { repository.putSpice(spiceId, nama, jenis, file) }.fold(
                    onSuccess = {
                        if (it.status == "success") SpiceActionUIState.Success(it.message)
                        else SpiceActionUIState.Error(it.message)
                    },
                    onFailure = { SpiceActionUIState.Error(it.message ?: "Unknown error") }
                )
                state.copy(spiceAction = result)
            }
        }
    }

    fun deleteSpice(spiceId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(spiceAction = SpiceActionUIState.Loading) }
            _uiState.update { state ->
                val result = runCatching { repository.deleteSpice(spiceId) }.fold(
                    onSuccess = {
                        if (it.status == "success") SpiceActionUIState.Success(it.message)
                        else SpiceActionUIState.Error(it.message)
                    },
                    onFailure = { SpiceActionUIState.Error(it.message ?: "Unknown error") }
                )
                state.copy(spiceAction = result)
            }
        }
    }
}