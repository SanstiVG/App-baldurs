package com.santiagovg.baldurswiki.ui.layout

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.tooling.preview.Preview
import com.santiagovg.baldurswiki.R
import com.santiagovg.baldurswiki.ui.theme.BaldursWikiTheme
import com.santiagovg.baldurswiki.DrawableStringPair

// Step: Align your body - Alignment
// Imagenes con texto en una columna
@Composable
fun PersonajesElement(
    @DrawableRes drawable: Int,
    @StringRes text: Int,
    modifier: Modifier = Modifier
) {
    Column(
        //Centrar
        //Column: Start, CenterHorizontally, End
        //Row: Top, CenterVertically, Bottom
        //Box: TopStart, TopCenter, TopEnd, CenterStart, Center, CenterEnd, BottomStart, BottomCenter, BottomEnd
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Image(
            //Imagen
            painter = painterResource(drawable),
            contentDescription = null,
            //Escala para rellenar: Fit, FillBounds, Crop
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(88.dp)
                //Forma circular
                .clip(RoundedCornerShape(8.dp))

        )
        Text(
            text = stringResource(text),
            modifier = Modifier.paddingFromBaseline(top = 24.dp, bottom = 8.dp),
            style = MaterialTheme.typography.bodyMedium

        )
    }
}
// Step: Align your body row - Arrangements
@Composable
fun PersonajesRow(
    modifier: Modifier = Modifier
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = modifier
    ) {
        items(personajesData) {
                item -> PersonajesElement(item.drawable,item.text)
        }
    }
}
private val personajesData = listOf(
    R.drawable.pfp1_astarion to R.string.nombre_astarion,
    R.drawable.pfp2_gale to R.string.nombre_gale,
    R.drawable.pfp3_karlach to R.string.nombre_karlach,
    R.drawable.pfp4_laezel to R.string.nombre_laezel,
    R.drawable.pfp5_shadowheart to R.string.nombre_shadowheart,
    R.drawable.pfp6_wyll to R.string.nombre_wyll,
    R.drawable.pfp7_halsin to R.string.nombre_halsin,
    R.drawable.pfp8_jaheira to R.string.nombre_jaheria,
    R.drawable.pfp9_minsc to R.string.nombre_minsc,
    R.drawable.pfp10_minthara to R.string.nombre_minthara,
).map { DrawableStringPair(it.first, it.second) }

@Preview(showBackground = true, backgroundColor = 0xFFF5F0EE)
@Composable
fun PersonajesRowPreview() {
    BaldursWikiTheme { PersonajesRow() }
}
@Preview(showBackground = true, backgroundColor = 0xFFF5F0EE)
@Composable
fun PersonajesElementPreview() {
    BaldursWikiTheme {
        PersonajesElement(
            drawable = R.drawable.pfp1_astarion,
            text = R.string.nombre_astarion,
            modifier = Modifier.padding(8.dp)
        )
    }
}



