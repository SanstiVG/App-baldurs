package com.santiagovg.baldurswiki.ui.layout

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/**
 * Muestra un título y su contenido si se le clickea.
 *
 * @param info el título
 * @param textoInfo contenido que se muestra al clickear
 * @param expandido bool que indica si se le ha pulsado
 * @param onClick acción que se ejecuta al pulsar
 */
@Composable
fun InfoRow(info: String, textoInfo: String, expandido: Boolean, onClick: () -> Unit) {
    InfoRowSpacer(visible = expandido)
    Surface(
        modifier = Modifier
            .fillMaxWidth(),
        shadowElevation = 2.dp,
        onClick = onClick
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .animateContentSize()
        ) {
            Row {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = info,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            if (expandido) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = textoInfo,
                    textAlign = TextAlign.Justify
                )
            }
        }
    }
    InfoRowSpacer(visible = expandido)
}

@Composable
fun InfoRowSpacer(visible: Boolean) {
    AnimatedVisibility(visible = visible) {
        Spacer(modifier = Modifier.height(8.dp))
    }
}