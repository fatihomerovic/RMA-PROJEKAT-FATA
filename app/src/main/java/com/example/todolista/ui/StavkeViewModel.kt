package com.example.todolista.ui

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.setValue
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolista.model.Zadatak
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.json.JSONArray
import org.json.JSONObject

private val Context.dataStore by preferencesDataStore(name = "zadaci")
private val KLJUC_ZADACI = stringPreferencesKey("lista")

// Jedno mjesto gdje se čuva lista. ViewModel preživljava rotaciju ekrana.
class StavkeViewModel(app: Application) : AndroidViewModel(app) {

    val zadaci = mutableStateListOf(
        Zadatak(1, "Završiti prezentaciju iz informatike", "Škola"),
        Zadatak(2, "Napisati sastav iz njemačkog", "Škola"),
        Zadatak(3, "Pripremiti materijale za školski projekat", "Škola")
    )

    // Odabrani filter: 0 = Sve, 1 = Neoznačene, 2 = Označene
    // U ViewModelu ostaje i poslije rotacije i povratka sa detalja
    var filter by mutableIntStateOf(0)

    private var sljedeciId = 4

    // Pri pokretanju učitava sačuvanu listu (ako postoji)
    init {
        val json = runBlocking { getApplication<Application>().dataStore.data.first()[KLJUC_ZADACI] }
        if (json != null) {
            val niz = JSONArray(json)
            zadaci.clear()
            for (i in 0 until niz.length()) {
                val o = niz.getJSONObject(i)
                zadaci.add(
                    Zadatak(o.getInt("id"), o.getString("naziv"), o.getString("kategorija"), o.getBoolean("zavrsen"))
                )
            }
            sljedeciId = (zadaci.maxOfOrNull { it.id } ?: 0) + 1
        }
    }

    // Cijelu listu pretvara u JSON i upisuje u DataStore
    private fun sacuvaj() {
        val niz = JSONArray()
        zadaci.forEach {
            niz.put(
                JSONObject()
                    .put("id", it.id)
                    .put("naziv", it.naziv)
                    .put("kategorija", it.kategorija)
                    .put("zavrsen", it.zavrsen)
            )
        }
        val json = niz.toString()
        viewModelScope.launch {
            getApplication<Application>().dataStore.edit { it[KLJUC_ZADACI] = json }
        }
    }

    fun dodaj(naziv: String, kategorija: String) {
        zadaci.add(Zadatak(sljedeciId, naziv.trim(), kategorija))
        sljedeciId++
        sacuvaj()
    }

    fun obrisi(zadatak: Zadatak) {
        zadaci.removeAll { it.id == zadatak.id }
        sacuvaj()
    }

    // Za dugme Poništi: vraća zadatak na istu poziciju
    fun vrati(zadatak: Zadatak, pozicija: Int) {
        zadaci.add(pozicija.coerceIn(0, zadaci.size), zadatak)
        sacuvaj()
    }

    // Označava ili skida oznaku "završen"
    fun oznaci(id: Int) {
        val i = zadaci.indexOfFirst { it.id == id }
        if (i >= 0) {
            zadaci[i] = zadaci[i].copy(zavrsen = !zadaci[i].zavrsen)
            sacuvaj()
        }
    }

    // Zamjenjuje zadatak sa istim id novim vrijednostima (copy() iz data class)
    fun izmijeni(id: Int, naziv: String, kategorija: String) {
        val i = zadaci.indexOfFirst { it.id == id }
        if (i >= 0) {
            zadaci[i] = zadaci[i].copy(naziv = naziv.trim(), kategorija = kategorija)
            sacuvaj()
        }
    }
}