package com.santiagovg.baldurswiki.navegacion

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.santiagovg.baldurswiki.ui.layout.HomeScreen
import com.santiagovg.baldurswiki.ui.layout.PantallaCuenta
import com.santiagovg.baldurswiki.ui.layout.PantallaFicha
import com.santiagovg.baldurswiki.ui.layout.PantallaInfo
import com.santiagovg.baldurswiki.ui.layout.PantallaLogin
import com.santiagovg.baldurswiki.ui.layout.PantallaRegistro
import com.google.firebase.auth.FirebaseAuth

@Composable
fun GestionNavegacion(auth: FirebaseAuth, pilaNavegacion: MutableList<Routes>, lazyListState: LazyListState, modifier: Modifier = Modifier) {
    //val pilaNavegacion = rememberNavBackStack(Routes.Home)

    NavDisplay(
        backStack = pilaNavegacion,
        onBack = {pilaNavegacion.removeLastOrNull()},
        entryProvider = { key->
            when(key) {
                is Routes.Login -> NavEntry(key) {
                    PantallaLogin(
                        auth = auth,
                        navegaHome = {
                            pilaNavegacion.add(Routes.Home)
                        },
                        navegaRegistro = {
                            pilaNavegacion.add(Routes.Registro)
                        }
                    )
                }
                is Routes.Registro -> NavEntry(key){
                    PantallaRegistro(
                        auth = auth,
                        navegaAtras = {
                            pilaNavegacion.removeLastOrNull()
                        }
                    )
                }
                is Routes.Home -> NavEntry(key){
                    HomeScreen(lazyListState = lazyListState)
                }
                is Routes.Cuenta -> NavEntry(key) {
                    PantallaCuenta()
                }
                is Routes.Ficha -> NavEntry(key) {
                    PantallaFicha()
                }

                is Routes.Info -> NavEntry(key) {
                    PantallaInfo()
                }


                else -> NavEntry(Routes.Error){
                    Text("Error")
                }
            }
        }
    )
}