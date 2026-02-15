package com.santiagovg.baldurswiki.ui.layout

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import com.santiagovg.baldurswiki.R

/**
 * Cada ítem contiene un título y un texto asociado que se muestra u oculta al hacer clic sobre el título.
 *
 * @param modifier modificador para personalizar el diferentes opciones
 */
@Composable
fun PantallaInfo(modifier: Modifier = Modifier) {
    var expandirInfo by remember {
        mutableStateOf<String?>(null)
    }
    //He usado la IA para ayudarme a entender como hacer que los items tengan el título y el texto del contenido diferentes para cada uno
    val infoTitulos = stringArrayResource(R.array.info_titulos)
    val infoTextos = stringArrayResource(R.array.info_textos)
    val itemsInfo = infoTitulos.mapIndexed { texto, titulo ->
        InfoItem(titulo, infoTextos[texto])
    }
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("INFORMACIÓN ADICIONAL",style = MaterialTheme.typography.titleLarge)
        LazyColumn {
            items(itemsInfo) { item ->
                InfoRow(
                    info = item.titulo,
                    textoInfo = item.contenido,
                    expandido = expandirInfo == item.titulo,
                    onClick = {
                        expandirInfo =
                            if (expandirInfo == item.titulo) null else item.titulo
                    }
                )
            }
        }
    }
}
data class InfoItem(
    val titulo: String,
    val contenido: String
)
