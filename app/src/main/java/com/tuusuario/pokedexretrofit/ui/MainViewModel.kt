package com.tuusuario.pokedexretrofit.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuusuario.pokedexretrofit.data.model.PokemonDetail
import com.tuusuario.pokedexretrofit.data.repository.PokemonRepository
import kotlinx.coroutines.launch

sealed class DetailUiState {
    object Idle : DetailUiState()
    object Loading : DetailUiState()
    data class Success(val data: PokemonDetail) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}

class MainViewModel(
    private val repository: PokemonRepository = PokemonRepository()
) : ViewModel() {

    private val _state = MutableLiveData<DetailUiState>(DetailUiState.Idle)
    val state: LiveData<DetailUiState> = _state

    fun loadPokemon(id: Int) {
        _state.value = DetailUiState.Loading
        viewModelScope.launch {
            try {
                val detail = repository.fetchPokemon(id)
                _state.value = DetailUiState.Success(detail)
            } catch (e: Exception) {
                _state.value = DetailUiState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}


