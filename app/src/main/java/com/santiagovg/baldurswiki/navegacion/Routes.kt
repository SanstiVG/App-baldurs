package com.santiagovg.baldurswiki.navegacion

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes: NavKey {
    @Serializable
    data object Home: Routes()

    @Serializable
    data object Ficha: Routes()
    @Serializable
    data object Cuenta: Routes()
    @Serializable
    data object Info: Routes()
    @Serializable
    data object Login: Routes()
    @Serializable
    data object Registro: Routes()

    @Serializable
    data object Error: Routes()
}