package com.example.todolista.ui.screens

import android.content.res.Configuration
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todolista.R
import com.example.todolista.ui.theme.ToDoListaTheme

@Composable
fun PocetniEkran(
    onZapocniClick: () -> Unit,
    modifier: Modifier = Modifier,
    animiraj: Boolean = true
) {
    // rememberSaveable: animacija se ne ponavlja pri rotaciji ekrana
    var prikazano by rememberSaveable { mutableStateOf(!animiraj) }
    LaunchedEffect(Unit) { prikazano = true }
    val alpha by animateFloatAsState(
        targetValue = if (prikazano) 1f else 0f,
        animationSpec = tween(durationMillis = 1000),
        label = "pocetniAlpha"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(R.drawable.logo_privremeni),
            contentDescription = stringResource(R.string.logo_opis),
            modifier = Modifier.size(120.dp).alpha(alpha)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = stringResource(R.string.pocetni_naslov),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.alpha(alpha)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = stringResource(R.string.pocetni_opis),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = onZapocniClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.dugme_zapocni))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PocetniEkranPreview() {
    ToDoListaTheme {
        PocetniEkran(onZapocniClick = {}, animiraj = false)
    }
}

@Preview(
    name = "Tamna tema",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun PocetniEkranTamnaPreview() {
    ToDoListaTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            PocetniEkran(onZapocniClick = {}, animiraj = false)
        }
    }
}

@Preview(
    name = "Landscape",
    showBackground = true,
    widthDp = 800,
    heightDp = 360
)
@Composable
fun PocetniEkranLandscapePreview() {
    ToDoListaTheme {
        PocetniEkran(onZapocniClick = {}, animiraj = false)
    }
}
