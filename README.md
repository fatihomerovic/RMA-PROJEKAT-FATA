## Brisanje stavke s potvrdom i Poništi (Ajla Serdarević)

Klik na ikonu kante otvara dijalog "Obrisati ...?". Nakon potvrde stavka se
briše, a Snackbar "Zadatak obrisan" nudi dugme "Poništi" koje vraća stavku na
istu poziciju. Kad su sve stavke obrisane, prikazuje se poruka da je lista prazna.

### Testovi

| # | Test | Očekivano | Rezultat | Slika |
|---|------|-----------|----------|-------|
| 1 | Klik na kantu | Otvara se dijalog "Obrisati ...?" s dugmadima Otkaži i Obriši | Prošao | ![](docs/screenshots/brisanje_dijalog.png) |
| 2 | Obriši | Stavka nestaje, pojavljuje se Snackbar s dugmetom Poništi | Prošao | ![](docs/screenshots/brisanje_snackbar.png) |
| 3 | Poništi | Stavka se vraća na isto mjesto | Prošao | ![](docs/screenshots/brisanje_ponisti.png) |
| 4 | Brisanje svih stavki | Poruka da je lista prazna | Prošao | ![](docs/screenshots/brisanje_prazna_lista.png) |
