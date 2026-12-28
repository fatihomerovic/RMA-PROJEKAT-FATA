package com.example.todolista.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.todolista.R
import com.example.todolista.model.KATEGORIJE

// Isti dijalog služi za dodavanje i za izmjenu.
// Za dodavanje se podrazumijevaju: Novi zadatak, Dodaj, prazno polje.
// Za izmjenu se šalju: Uredi zadatak, Sačuvaj i trenutne vrijednosti.
@Composable
fun DodajStavkuDijalog(
    onPotvrdi: (String, String) -> Unit,
    onOdustani: () -> Unit,
    naslov: String = stringResource(R.string.dijalog_nova_stavka),
    tekstDugmeta: String = stringResource(R.string.dijalog_dodaj),
    pocetniNaziv: String = "",
    pocetnaKategorija: String = KATEGORIJE.first()
) {
    var naziv by rememberSaveable { mutableStateOf(pocetniNaziv) }
    var kategorija by rememberSaveable { mutableStateOf(pocetnaKategorija) }
    var greska by rememberSaveable { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onOdustani,
        title = { Text(naslov) },
        text = {
            // verticalScroll: u landscape modu sadržaj se može skrolovati
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                OutlinedTextField(
                    value = naziv,
                    onValueChange = {
                        naziv = it
                        greska = false
                    },
                    label = { Text(stringResource(R.string.polje_naziv)) },
                    singleLine = true,
                    isError = greska,
                    supportingText = {
                        if (greska) Text(stringResource(R.string.greska_prazan_naziv))
                    }
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = stringResource(R.string.polje_kategorija),
                    style = MaterialTheme.typography.labelLarge
                )
                KATEGORIJE.forEach { opcija ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { kategorija = opcija },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = kategorija == opcija,
                            onClick = { kategorija = opcija }
                        )
                        Text(opcija)
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                // Prazan naziv ili samo razmaci se ne čuvaju
                if (naziv.isBlank()) {
                    greska = true
                } else {
                    onPotvrdi(naziv.trim(), kategorija)
                }
            }) {
                Text(tekstDugmeta)
            }
        },
        dismissButton = {
            TextButton(onClick = onOdustani) {
                Text(stringResource(R.string.dijalog_otkazi))
            }
        }
    )
}