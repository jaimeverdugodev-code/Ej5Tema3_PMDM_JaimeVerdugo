package com.example.camisas_api.ViewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.camisas_api.data.repository.CamisaRepository
import com.example.camisas_api.model.domain.Camisa
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CamisaViewModel @Inject constructor(
    private val repository: CamisaRepository
) : ViewModel() {

    private val _camisas = MutableLiveData<List<Camisa>>()
    val camisas: LiveData<List<Camisa>> get() = _camisas

    fun loadCamisas() {
        viewModelScope.launch {
            try {
                _camisas.value = repository.getCamisas()
                Log.d("CamisaViewModel", "Camisas loaded successfully.")
            } catch (e: Exception) {
                Log.e("CamisaViewModel", "Error loading camisas", e)
            }
        }
    }

    fun addCamisa(camisa: Camisa) {
        viewModelScope.launch {
            try {
                repository.addCamisa(camisa)
                Log.d("CamisaViewModel", "Camisa added successfully.")
                loadCamisas() // Refresh the list
            } catch (e: Exception) {
                Log.e("CamisaViewModel", "Error adding camisa", e)
            }
        }
    }

    fun updateCamisa(camisa: Camisa) {
        viewModelScope.launch {
            try {
                repository.updateCamisa(camisa)
                Log.d("CamisaViewModel", "Camisa updated successfully.")
                loadCamisas() // Refresh the list
            } catch (e: Exception) {
                Log.e("CamisaViewModel", "Error updating camisa", e)
            }
        }
    }

    fun deleteCamisa(id: Int) {
        viewModelScope.launch {
            try {
                repository.deleteCamisa(id)
                Log.d("CamisaViewModel", "Camisa deleted successfully.")
                // Update the local list to reflect the deletion in the UI
                _camisas.value?.let { currentList ->
                    _camisas.value = currentList.filterNot { it.id == id }
                }
            } catch (e: Exception) {
                Log.e("CamisaViewModel", "Error deleting camisa", e)
            }
        }
    }
}
