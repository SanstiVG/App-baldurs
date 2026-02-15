package com.santiagovg.baldurswiki

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.santiagovg.baldurswiki.navegacion.GestionNavegacion
import com.santiagovg.baldurswiki.navegacion.Routes
import com.santiagovg.baldurswiki.ui.theme.BaldursWikiTheme
import com.santiagovg.baldurswiki.ui.layout.*
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private lateinit var auth: FirebaseAuth
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        auth = Firebase.auth
        super.onCreate(savedInstanceState)
        // [Guideline MD3]: Edge-to-Edge
        // Habilita el dibujo detrás de las barras del sistema para una experiencia inmersiva.
        enableEdgeToEdge()

        setContent {
            val windowSizeClass = calculateWindowSizeClass(this)
            MySootheApp(windowSizeClass,auth)
        }
    }
}


// Step: MySoothe App - Portrait
@Composable
fun MySootheAppPortrait(pilaNavegacion: MutableList<Routes>,auth: FirebaseAuth) {
    val lazyListState = rememberLazyListState()
    var editMessageShown by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()
    val estaLogin = (pilaNavegacion.last() == Routes.Login) || (pilaNavegacion.last() == Routes.Registro)
    // Shows the message about edit feature.
    suspend fun showEditMessage() {
        if (!editMessageShown) {
            editMessageShown = true
            delay(3000L)
            editMessageShown = false
        }
    }
    BaldursWikiTheme {

        // [Guideline MD3]: Contenedor Principal (Scaffold)
        // Usamos Scaffold para asegurar que la aplicación respete las guías de diseño
        // y maneje automáticamente los 'insets' (espacio para la barra de estado y navegación).
        if (!estaLogin) {
            Scaffold(
                bottomBar = { SootheBottomNavigation(pilaNavegacion) },
                floatingActionButton = {
                    HomeFloatingActionButton(
                        extended = lazyListState.isScrollingUp(),
                        onClick = {
                            coroutineScope.launch {
                                showEditMessage()
                            }
                        }
                    )
                }
            ) { padding ->
                GestionNavegacion(auth,pilaNavegacion,lazyListState,modifier = Modifier.padding(padding))
                EditMessage(editMessageShown)
            }
        } else {
            GestionNavegacion(auth,pilaNavegacion,lazyListState,modifier = Modifier)
        }

    }
}


// Step: Landscape Mode
@Composable
fun MySootheAppLandscape(pilaNavegacion: MutableList<Routes>,auth: FirebaseAuth){
    val lazyListState = rememberLazyListState()
    var editMessageShown by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()
    val estaLogin = (pilaNavegacion.last() == Routes.Login) || (pilaNavegacion.last() == Routes.Registro)
    // Shows the message about edit feature.
    suspend fun showEditMessage() {
        if (!editMessageShown) {
            editMessageShown = true
            delay(3000L)
            editMessageShown = false
        }
    }
    BaldursWikiTheme {
        // [Guideline MD3]: Consistencia en Layout
        // Usamos Scaffold también en horizontal para manejar el color de fondo y
        // proteger el contenido de la barra de estado (status bar) mediante el padding.
        if (!estaLogin) {
            Scaffold(
                floatingActionButton = {
                    HomeFloatingActionButton(
                        extended = lazyListState.isScrollingUp(),
                        onClick = {
                            coroutineScope.launch {
                                showEditMessage()
                            }
                        }

                    )
                }
            ) { padding ->
                Row(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize()
                ) {
                    SootheNavigationRail(pilaNavegacion)
                    // [Guideline MD3]: Layout Responsivo
                    // Usamos .weight(1f) para que el contenido ocupe todo el espacio restante.
                    // Esto es crucial para la adaptabilidad en tablets y plegables.

                    GestionNavegacion(auth,pilaNavegacion,lazyListState,modifier = Modifier.weight(1f))
                }
                EditMessage(editMessageShown)
            }
        } else {
            Row(
                modifier = Modifier
                    .padding()
                    .fillMaxSize()
            ) {
                GestionNavegacion(auth,pilaNavegacion,lazyListState,modifier = Modifier.weight(1f))
            }
        }

    }
}

// Step: MySoothe App
@Composable
fun MySootheApp(windowSize: WindowSizeClass,auth: FirebaseAuth) {
    val pilaNavegacion = remember { mutableStateListOf<Routes>(Routes.Login) }
    // [Accesibilidad]: Adaptabilidad
    // Cambiar la UI según el tamaño mejora la accesibilidad visual y motora,
    // ofreciendo controles más grandes o mejor posicionados según el dispositivo.
    when (windowSize.widthSizeClass) {
        WindowWidthSizeClass.Compact -> {
            MySootheAppPortrait(pilaNavegacion,auth)
        }
        WindowWidthSizeClass.Expanded, WindowWidthSizeClass.Medium -> {
            MySootheAppLandscape(pilaNavegacion,auth)
        }
        else -> MySootheAppPortrait(pilaNavegacion,auth)
    }
}

public data class DrawableStringPair(
    @DrawableRes val drawable: Int,
    @StringRes val text: Int,
    @StringRes val contentDescription: Int? = null
)
