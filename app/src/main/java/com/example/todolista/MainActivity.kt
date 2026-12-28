package com.example.todolista

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todolista.ui.StavkeViewModel
import com.example.todolista.ui.screens.DetaljiEkran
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
fun AppEkrani(viewModel: StavkeViewModel = viewModel()) {
    // rememberSaveable čuva stanje i nakon rotacije ekrana
    var ekran by rememberSaveable { mutableStateOf(Ekran.POCETNI) }
    // id odabranog zadatka (null = nijedan nije odabran, vidi se lista)
    var odabraniId by rememberSaveable { mutableStateOf<Int?>(null) }

    val odabrani = odabraniId?.let { id -> viewModel.zadaci.firstOrNull { it.id == id } }

    // Sistemsko dugme nazad vraća na listu, a ne izlazi iz aplikacije
    BackHandler(enabled = odabrani != null) { odabraniId = null }
    BackHandler(enabled = odabrani == null && ekran == Ekran.GLAVNI) { ekran = Ekran.POCETNI }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        when {
            ekran == Ekran.POCETNI -> PocetniEkran(
                onZapocniClick = { ekran = Ekran.GLAVNI },
                modifier = Modifier.safeDrawingPadding()
            )
            odabrani != null -> DetaljiEkran(
                zadatak = odabrani,
                onNazadClick = { odabraniId = null },
                onSacuvaj = { naziv, kategorija ->
                    viewModel.izmijeni(odabrani.id, naziv, kategorija)
                },
                onObrisi = {
                    viewModel.obrisi(odabrani)
                    odabraniId = null
                },
                modifier = Modifier.safeDrawingPadding()
            )
            else -> GlavniEkran(
                viewModel = viewModel,
                onNazadClick = { ekran = Ekran.POCETNI },
                onStavkaKlik = { odabraniId = it }
            )
        }
    }
}