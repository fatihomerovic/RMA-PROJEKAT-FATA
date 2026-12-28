package com.example.todolista.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todolista.R
import com.example.todolista.model.Zadatak
import com.example.todolista.ui.theme.ToDoListaTheme

// Ekran detalja: prikazuje sva polja jednog zadatka.
@Composable
fun DetaljiEkran(
    zadatak: Zadatak,
    onNazadClick: () -> Unit,
    modifier: Modifier = Modifier
) {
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
            // Naziv je naslov, ostala polja su ispod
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
        }
        Button(
            onClick = onNazadClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.dugme_nazad))
        }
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
            onNazadClick = {}
        )
    }
}
