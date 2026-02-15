package com.santiagovg.baldurswiki.ui.layout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import com.santiagovg.baldurswiki.R

/**
 * Pantalla que muestra unas tareas para crear un personaje y eliminar las tareas cuando se hayan hecho
 *
 * @param modifier modificador para cambiar algunas opciones de los elementos
 */
@Composable
fun PantallaFicha(modifier: Modifier = Modifier) {
    val listaTareasFicha = stringArrayResource(R.array.tareasficha)
    val tareas = remember{ mutableStateListOf(*listaTareasFicha) }
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("FICHA DE PERSONAJE")
        LazyColumn {
            items(tareas, key= {it})
            { tarea -> TareaFicha(
                    tarea = tarea,
                    onRemove = { tareas.remove(tarea) })
            }
        }

    }
}
