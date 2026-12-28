package com.example.todolista.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.todolista.model.Zadatak

// Jedno mjesto gdje se čuva lista. ViewModel preživljava rotaciju ekrana.
class StavkeViewModel : ViewModel() {

    val zadaci = mutableStateListOf(
        Zadatak(1, "Završiti prezentaciju iz informatike", "Škola"),
        Zadatak(2, "Napisati sastav iz njemačkog", "Škola"),
        Zadatak(3, "Pripremiti materijale za školski projekat", "Škola")
    )

    // Odabrani filter: 0 = Sve, 1 = Neoznačene, 2 = Označene
    // U ViewModelu ostaje i poslije rotacije i povratka sa detalja
    var filter by mutableIntStateOf(0)

    private var sljedeciId = 4

    fun dodaj(naziv: String, kategorija: String) {
        zadaci.add(Zadatak(sljedeciId, naziv.trim(), kategorija))
        sljedeciId++
    }

    fun obrisi(zadatak: Zadatak) {
        zadaci.removeAll { it.id == zadatak.id }
    }

    // Za dugme Poništi: vraća zadatak na istu poziciju
    fun vrati(zadatak: Zadatak, pozicija: Int) {
        zadaci.add(pozicija.coerceIn(0, zadaci.size), zadatak)
    }

    // Označava ili skida oznaku "završen"
    fun oznaci(id: Int) {
        val i = zadaci.indexOfFirst { it.id == id }
        if (i >= 0) {
            zadaci[i] = zadaci[i].copy(zavrsen = !zadaci[i].zavrsen)
        }
    }

    // Zamjenjuje zadatak sa istim id novim vrijednostima (copy() iz data class)
    fun izmijeni(id: Int, naziv: String, kategorija: String) {
        val i = zadaci.indexOfFirst { it.id == id }
        if (i >= 0) {
            zadaci[i] = zadaci[i].copy(naziv = naziv.trim(), kategorija = kategorija)
        }
    }
}