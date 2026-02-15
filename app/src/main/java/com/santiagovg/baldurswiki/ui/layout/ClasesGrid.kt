package com.santiagovg.baldurswiki.ui.layout

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.santiagovg.baldurswiki.DrawableStringPair
import com.santiagovg.baldurswiki.R
import com.santiagovg.baldurswiki.ui.theme.BaldursWikiTheme

// Step: Favorite collection card - Material Surface
@Composable
fun FavoriteCollectionCard(
    @DrawableRes imagen: Int,
    @StringRes texto: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.width(175.dp)
        ) {
            Image(
                painter = painterResource(imagen),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(80.dp)
            )
            Text(
                text = stringResource(texto)
            )
        }
    }
}
// Step: Favorite collections grid - LazyGrid
@Composable
fun FavoriteCollectionsGrid(
    modifier: Modifier = Modifier
) {
    LazyHorizontalGrid(
        rows = GridCells.Fixed(2),
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier.height(168.dp)
    ) {
        items(favoriteCollectionsData) {
                item -> FavoriteCollectionCard(
            item.drawable,
            item.text,
            Modifier.height(80.dp)
        )
        }
    }
}
private val favoriteCollectionsData = listOf(
    R.drawable.clases1_barbaro to R.string.clase1_barbaro,
    R.drawable.clases2_bardo to R.string.clase2_bardo,
    R.drawable.clases3_clerigo to R.string.clase3_clerigo,
    R.drawable.clases4_druida to R.string.clase4_druida,
    R.drawable.clases5_guerrero to R.string.clase5_guerrero,
    R.drawable.clases6_monje to R.string.clase6_monje,
    R.drawable.clases7_paladin to R.string.clase7_paladin,
    R.drawable.clases8_cazador to R.string.clase8_cazador,
    R.drawable.clases9_asesino to R.string.clase9_asesino,
    R.drawable.clases10_hechicero to R.string.clase10_hechicero,
    R.drawable.clases11_brujo to R.string.clase11_brujo,
    R.drawable.clases12_mago to R.string.clase12_mago


).map { DrawableStringPair(it.first, it.second) }
@Preview(showBackground = true, backgroundColor = 0xFFF5F0EE)
@Composable
fun FavoriteCollectionsGridPreview() {
    BaldursWikiTheme { FavoriteCollectionsGrid() }
}
@Preview(showBackground = true, backgroundColor = 0xFFF5F0EE)
@Composable
fun FavoriteCollectionCardPreview() {
    BaldursWikiTheme {
        FavoriteCollectionCard(
            imagen = R.drawable.clases2_bardo,
            texto = R.string.clase2_bardo,
            modifier = Modifier.padding(8.dp)
        )
    }
}

