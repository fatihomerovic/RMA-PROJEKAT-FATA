package com.example.todolista.model

// Stavka naše aplikacije je Zadatak.
data class Zadatak(
    val id: Int,
    val naziv: String,
    val kategorija: String,
    val zavrsen: Boolean = false
)

val KATEGORIJE = listOf("Škola", "Lično", "Kupovina", "Zdravlje")
