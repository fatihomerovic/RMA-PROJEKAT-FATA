package com.example.todolista

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.todolista.ui.screens.GlavniEkran
import com.example.todolista.ui.screens.PocetniEkran
import com.example.todolista.ui.theme.ToDoListaTheme

enum class Ekran { POCETNI, GLAVNI }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ToDoListaTheme {
                AppEkrani()
            }
        }
    }
}

@Composable
fun AppEkrani() {
    // rememberSaveable (a ne obični remember) čuva stanje pri rotaciji ekrana
    var trenutniEkran by rememberSaveable { mutableStateOf(Ekran.POCETNI) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeDrawingPadding()
    ) {
        when (trenutniEkran) {
            Ekran.POCETNI -> PocetniEkran(
                onZapocniClick = { trenutniEkran = Ekran.GLAVNI }
            )
            Ekran.GLAVNI -> GlavniEkran(
                onNazadClick = { trenutniEkran = Ekran.POCETNI }
            )
        }
    }
}
