package com.example.todolista.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todolista.R
import com.example.todolista.model.Zadatak
import com.example.todolista.ui.StavkeViewModel
import com.example.todolista.ui.components.DodajStavkuDijalog
import com.example.todolista.ui.components.ObrisiStavkuDijalog
import com.example.todolista.ui.components.StavkaKartica
import com.example.todolista.ui.theme.ToDoListaTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GlavniEkran(
    viewModel: StavkeViewModel,
    onNazadClick: () -> Unit,
    onStavkaKlik: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val zadaci = viewModel.zadaci

    // Stanje koje mora preživjeti rotaciju
    var prikaziDijalog by rememberSaveable { mutableStateOf(false) }
    var filter by rememberSaveable { mutableIntStateOf(0) } // 0 = Sve, 1 = Neoznačene, 2 = Označene

    // Zadatak za koji je otvoren dijalog brisanja (null = nijedan)
    var zaBrisanje by remember { mutableStateOf<Zadatak?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val porukaObrisano = stringResource(R.string.stavka_obrisana)
    val akcijaPonisti = stringResource(R.string.ponisti)

    val prikazani = when (filter) {
        1 -> zadaci.filter { !it.zavrsen }
        2 -> zadaci.filter { it.zavrsen }
        else -> zadaci.toList()
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.glavni_naslov, zadaci.size)) },
                navigationIcon = {
                    IconButton(onClick = onNazadClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.dugme_nazad)
                        )
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            FloatingActionButton(onClick = { prikaziDijalog = true }) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.dodaj_stavku)
                )
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = filter == 0,
                    onClick = { filter = 0 },
                    label = { Text(stringResource(R.string.filter_sve)) }
                )
                FilterChip(
                    selected = filter == 1,
                    onClick = { filter = 1 },
                    label = { Text(stringResource(R.string.filter_neoznacene)) }
                )
                FilterChip(
                    selected = filter == 2,
                    onClick = { filter = 2 },
                    label = { Text(stringResource(R.string.filter_oznacene)) }
                )
            }

            if (zadaci.isEmpty()) {
                PorukaPrazno(stringResource(R.string.lista_prazna))
            } else if (prikazani.isEmpty()) {
                PorukaPrazno(stringResource(R.string.filter_prazan))
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(prikazani, key = { it.id }) { zadatak ->
                        StavkaKartica(
                            zadatak = zadatak,
                            onKlik = { onStavkaKlik(zadatak.id) },
                            onOznaci = { viewModel.oznaci(zadatak.id) },
                            onObrisi = { zaBrisanje = zadatak }
                        )
                    }
                }
            }
        }
    }

    if (prikaziDijalog) {
        DodajStavkuDijalog(
            onPotvrdi = { naziv, kategorija ->
                viewModel.dodaj(naziv, kategorija)
                prikaziDijalog = false
            },
            onOdustani = { prikaziDijalog = false }
        )
    }

    zaBrisanje?.let { zadatak ->
        ObrisiStavkuDijalog(
            naziv = zadatak.naziv,
            onPotvrdi = {
                val pozicija = zadaci.indexOfFirst { it.id == zadatak.id }
                viewModel.obrisi(zadatak)
                zaBrisanje = null
                scope.launch {
                    val rezultat = snackbarHostState.showSnackbar(
                        message = porukaObrisano,
                        actionLabel = akcijaPonisti
                    )
                    if (rezultat == SnackbarResult.ActionPerformed) {
                        viewModel.vrati(zadatak, pozicija)
                    }
                }
            },
            onOdustani = { zaBrisanje = null }
        )
    }
}

@Composable
fun PorukaPrazno(tekst: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = tekst,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PrazanListaPreview() {
    ToDoListaTheme {
        PorukaPrazno(stringResource(R.string.lista_prazna))
    }
}
