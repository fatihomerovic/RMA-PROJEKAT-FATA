package com.example.todolista.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todolista.R
import com.example.todolista.model.Zadatak
import com.example.todolista.ui.components.DodajStavkuDijalog
import com.example.todolista.ui.components.ObrisiStavkuDijalog
import com.example.todolista.ui.theme.ToDoListaTheme

// Ekran detalja: prikazuje sva polja zadatka i omogućava izmjenu.
@Composable
fun DetaljiEkran(
    zadatak: Zadatak,
    onNazadClick: () -> Unit,
    onSacuvaj: (String, String) -> Unit,
    onObrisi: () -> Unit,
    modifier: Modifier = Modifier
) {
    var prikaziUredi by rememberSaveable { mutableStateOf(false) }

    var prikaziBrisanje by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = zadatak.naziv,
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(24.dp))
            RedPodatka(
                natpis = stringResource(R.string.detalji_kategorija),
                vrijednost = zadatak.kategorija
            )
            Spacer(modifier = Modifier.height(16.dp))
            RedPodatka(
                natpis = stringResource(R.string.detalji_status),
                vrijednost = if (zadatak.zavrsen) {
                    stringResource(R.string.status_zavrsen)
                } else {
                    stringResource(R.string.status_aktivan)
                }
            )
            Spacer(modifier = Modifier.height(32.dp))
            OutlinedButton(onClick = { prikaziUredi = true }) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = null
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.uredi))
            }
            IconButton(onClick = { prikaziBrisanje = true }) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = stringResource(R.string.obrisi_stavku)
                )
            }
        }
        Button(
            onClick = onNazadClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.dugme_nazad))
        }
    }

    if (prikaziBrisanje) {
        ObrisiStavkuDijalog(
            naziv = zadatak.naziv,
            onPotvrdi = {
                prikaziBrisanje = false
                onObrisi()
            },
            onOdustani = { prikaziBrisanje = false }
        )
    }

    // Isti dijalog kao za dodavanje, ali sa naslovom, dugmetom i poljima za izmjenu
    if (prikaziUredi) {
        DodajStavkuDijalog(
            onPotvrdi = { naziv, kategorija ->
                onSacuvaj(naziv, kategorija)
                prikaziUredi = false
            },
            onOdustani = { prikaziUredi = false },
            naslov = stringResource(R.string.dijalog_uredi),
            tekstDugmeta = stringResource(R.string.dijalog_sacuvaj),
            pocetniNaziv = zadatak.naziv,
            pocetnaKategorija = zadatak.kategorija
        )
    }
}

@Composable
private fun RedPodatka(natpis: String, vrijednost: String) {
    Column {
        Text(
            text = natpis,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = vrijednost,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DetaljiEkranPreview() {
    ToDoListaTheme {
        DetaljiEkran(
            zadatak = Zadatak(1, "Završiti prezentaciju iz informatike", "Škola"),
            onNazadClick = {},
            onSacuvaj = { _, _ -> },
            onObrisi = {}
        )
    }
}