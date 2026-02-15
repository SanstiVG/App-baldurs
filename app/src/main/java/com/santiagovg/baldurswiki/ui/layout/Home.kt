package com.santiagovg.baldurswiki.ui.layout

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.santiagovg.baldurswiki.ui.theme.tituloSherwood
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.santiagovg.baldurswiki.R
import com.santiagovg.baldurswiki.ui.theme.BaldursWikiTheme


// Step: Home section - Slot APIs
@Composable
fun HomeSection(
    @StringRes title: Int,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Column(modifier) {
        Text(
            text = stringResource(title),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier
                .paddingFromBaseline(top = 40.dp, bottom = 16.dp)
                .padding(horizontal = 16.dp)
        )
        content()
    }
}
@Preview(showBackground = true, backgroundColor = 0xFFF5F0EE)
@Composable
fun HomeSectionPreview() {
    BaldursWikiTheme {
        HomeSection(R.string.personajes_titulo) {
            PersonajesRow()
        }
    }
}


// Step: Home screen - Scrolling
//Pantalla principal
@Composable
fun HomeScreen(
    lazyListState: LazyListState,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        state = lazyListState,
        modifier = modifier
    ) {
        item { Spacer(Modifier.height(16.dp)) }
        item { SearchBar(Modifier.padding(horizontal = 16.dp)) }

        item {
            Text(
                text = stringResource(R.string.titulo),
                fontFamily = tituloSherwood,
                fontSize = 40.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            CardBiografia(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            )
        }

        item {
            HomeSection(title = R.string.fotos_titulo) {
                CarouselFotos()
            }
        }

        item {
            HomeSection(title = R.string.personajes_titulo) {
                PersonajesRow()
            }
        }

        item {
            HomeSection(title = R.string.clases_titulo) {
                FavoriteCollectionsGrid()
            }
        }
    }
}

