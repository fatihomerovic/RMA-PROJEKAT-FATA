package com.example.todolista.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.todolista.R

@Composable
fun ObrisiStavkuDijalog(
    naziv: String,
    onPotvrdi: () -> Unit,
    onOdustani: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onOdustani,
        title = { Text(stringResource(R.string.obrisi_pitanje, naziv)) },
        confirmButton = {
            TextButton(onClick = onPotvrdi) {
                Text(stringResource(R.string.dijalog_obrisi))
            }
        },
        dismissButton = {
            TextButton(onClick = onOdustani) {
                Text(stringResource(R.string.dijalog_otkazi))
            }
        }
    )
}
