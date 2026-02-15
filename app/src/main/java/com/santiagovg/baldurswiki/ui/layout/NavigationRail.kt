package com.santiagovg.baldurswiki.ui.layout

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
//import com.santiagovg.baldurswiki.Navigation
import com.santiagovg.baldurswiki.R
import com.santiagovg.baldurswiki.navegacion.Routes
import com.santiagovg.baldurswiki.ui.theme.BaldursWikiTheme
import com.santiagovg.baldurswiki.ui.theme.menuColors

enum class ColoresFondo {
    MENU,
    PERFIL,
    FICHA,
    INFO
}
@Composable
fun SootheBottomNavigation(
    pilaNavegacion: MutableList<Routes>,
    modifier: Modifier = Modifier
) {
    val currentRoute = pilaNavegacion.last()

    var backgroundState by remember {
        mutableStateOf(ColoresFondo.MENU)
    }

    val backgroundColor by animateColorAsState(
        targetValue = when (backgroundState) {
            ColoresFondo.MENU -> MaterialTheme.menuColors.menu
            ColoresFondo.PERFIL -> MaterialTheme.menuColors.perfil
            ColoresFondo.FICHA -> MaterialTheme.menuColors.ficha
            ColoresFondo.INFO -> MaterialTheme.menuColors.info
        }
    )

    NavigationBar(
        containerColor = backgroundColor,
        modifier = modifier.background(backgroundColor),
        contentColor = backgroundColor
    ) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, null) },
            label = { Text(stringResource(R.string.bottom_navigation_menu)) },
            selected = currentRoute == Routes.Home,
            onClick = {
                pilaNavegacion.add(Routes.Home)
                backgroundState = ColoresFondo.MENU
            }
        )

        NavigationBarItem(
            icon = { Icon(Icons.Default.AccountCircle, null) },
            label = { Text(stringResource(R.string.bottom_navigation_perfil)) },
            selected = currentRoute == Routes.Cuenta,
            onClick = {
                pilaNavegacion.add(Routes.Cuenta)
                backgroundState = ColoresFondo.PERFIL
            }
        )

        NavigationBarItem(
            icon = { Icon(Icons.Default.AddCircle, null) },
            label = { Text(stringResource(R.string.bottom_navigation_ficha)) },
            selected = currentRoute == Routes.Ficha,
            onClick = {
                pilaNavegacion.add(Routes.Ficha)
                backgroundState = ColoresFondo.FICHA
            }
        )

        NavigationBarItem(
            icon = { Icon(Icons.Default.Info, null) },
            label = { Text(stringResource(R.string.bottom_navigation_info)) },
            selected = currentRoute == Routes.Info,
            onClick = {
                pilaNavegacion.add(Routes.Info)
                backgroundState = ColoresFondo.INFO
            }
        )
    }
}


// Step: Bottom navigation - Material
@Composable
fun SootheNavigationRail(pilaNavegacion: MutableList<Routes>,modifier: Modifier = Modifier) {
    val currentRoute = pilaNavegacion.last()

    var backgroundState by remember {
        mutableStateOf(ColoresFondo.MENU)
    }

    val backgroundColor by animateColorAsState(
        targetValue = when (backgroundState) {
            ColoresFondo.MENU -> MaterialTheme.menuColors.menu
            ColoresFondo.PERFIL -> MaterialTheme.menuColors.perfil
            ColoresFondo.FICHA -> MaterialTheme.menuColors.ficha
            ColoresFondo.INFO -> MaterialTheme.menuColors.info
        }
    )
    NavigationRail(
        modifier = modifier.padding(start = 8.dp, end = 8.dp).background(backgroundColor),
        containerColor = backgroundColor,
        contentColor = backgroundColor
    ) {
        Column(
            modifier = modifier.fillMaxHeight().background(backgroundColor),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            NavigationRailItem(
                icon = { Icon(Icons.Default.Home, null) },
                label = { Text(stringResource(R.string.bottom_navigation_menu)) },
                selected = currentRoute == Routes.Home,
                onClick = {
                    pilaNavegacion.add(Routes.Home)
                    backgroundState = ColoresFondo.MENU
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            NavigationRailItem(
                icon = { Icon(Icons.Default.AccountCircle, null) },
                label = { Text(stringResource(R.string.bottom_navigation_perfil)) },
                selected = currentRoute == Routes.Cuenta,
                onClick = {
                    pilaNavegacion.add(Routes.Cuenta)
                    backgroundState = ColoresFondo.PERFIL
                }
            )
            Spacer(modifier = Modifier.height(8.dp))

            NavigationRailItem(
                icon = { Icon(Icons.Default.AddCircle, null) },
                label = { Text(stringResource(R.string.bottom_navigation_ficha)) },
                selected = currentRoute == Routes.Ficha,
                onClick = {
                    pilaNavegacion.add(Routes.Ficha)
                    backgroundState = ColoresFondo.FICHA
                }
            )
            Spacer(modifier = Modifier.height(8.dp))

            NavigationRailItem(
                icon = { Icon(Icons.Default.Info, null) },
                label = { Text(stringResource(R.string.bottom_navigation_info)) },
                selected = currentRoute == Routes.Info,
                onClick = {
                    pilaNavegacion.add(Routes.Info)
                    backgroundState = ColoresFondo.INFO
                }
            )
        }
    }
}

