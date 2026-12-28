package com.example.todolista.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todolista.R
import com.example.todolista.model.Zadatak
import com.example.todolista.ui.theme.ToDoListaTheme

@Composable
fun StavkaKartica(
    zadatak: Zadatak,
    onKlik: () -> Unit,
    onOznaci: () -> Unit,
    onObrisi: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onKlik)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = zadatak.zavrsen,
                onCheckedChange = { onOznaci() }
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = zadatak.naziv,
                    style = MaterialTheme.typography.titleLarge,
                    // Označen zadatak je precrtan
                    textDecoration = if (zadatak.zavrsen) TextDecoration.LineThrough else null,
                    color = if (zadatak.zavrsen) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    }
                )
                Text(
                    text = zadatak.kategorija,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onObrisi) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = stringResource(R.string.obrisi_stavku)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StavkaKarticaPreview() {
    ToDoListaTheme {
        StavkaKartica(
            zadatak = Zadatak(1, "Završiti prezentaciju iz informatike", "Škola"),
            onKlik = {},
            onOznaci = {},
            onObrisi = {}
        )
    }
}
