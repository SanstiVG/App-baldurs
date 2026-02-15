package com.santiagovg.baldurswiki.mvvm

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.santiagovg.baldurswiki.R
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CuentaViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CuentaUiState())

    val uiState: StateFlow<CuentaUiState> = _uiState.asStateFlow()
    private val listaPersonajes = listOf(
        CuentaUiState(R.string.nombre_astarion,"Descripcion para Astarion", R.drawable.pfp1_astarion),
        CuentaUiState(R.string.nombre_gale,"Descripcion para Gale", R.drawable.pfp2_gale),
        CuentaUiState(R.string.nombre_karlach,"Descripcion para Karlach", R.drawable.pfp3_karlach),
        CuentaUiState(R.string.nombre_laezel,"Descripcion para Laezel", R.drawable.pfp4_laezel),
        CuentaUiState(R.string.nombre_shadowheart,"Descripcion para Corazón Sombrío", R.drawable.pfp5_shadowheart),
        CuentaUiState(R.string.nombre_wyll,"Descripcion para Wyll", R.drawable.pfp6_wyll),
        CuentaUiState(R.string.nombre_halsin,"Descripcion para Halsin", R.drawable.pfp7_halsin),
        CuentaUiState(R.string.nombre_jaheria,"Descripcion para Jaheira", R.drawable.pfp8_jaheira),
        CuentaUiState(R.string.nombre_minsc,"Descripcion para Minsc", R.drawable.pfp9_minsc),
        CuentaUiState(R.string.nombre_minthara,"Descripcion para Minthara", R.drawable.pfp10_minthara)
    )

    private var seleccionado = 0
    init {
         _uiState.value = listaPersonajes[seleccionado]
    }

    fun siguientePersonaje() {
        if(seleccionado >= listaPersonajes.size -1) {
            seleccionado = 0
        } else {
            seleccionado = (seleccionado + 1)
        }

        _uiState.value = listaPersonajes[seleccionado]

    }
}