# ToDoLista – RMA Grupa 1

ToDoLista (TGS Notes) je jednostavna Android aplikacija za školske i lične obaveze. Korisnik dodaje zadatke po kategorijama, uređuje ih, označava kao završene, filtrira i briše. Lista ostaje sačuvana i kad se aplikacija zatvori.

## Članovi grupe
- Fatih Omerovic – navigacija, označavanje i filter, bonusi (trajno čuvanje, brisanje sa detalja, ikona)
- Ajla Serdarević – boje i tema, brisanje sa poništavanjem
- Tarik Imamović – početni ekran, detalji i izmjena
- Aldin PREZIME – početni ekran (Vježba 2), README

## Funkcije
- Lista stavki, dodavanje, detalji, izmjena, brisanje sa poništavanjem
- Označavanje i filter
- Trajno čuvanje, tamna tema, ikona aplikacije

## Ekrani
![Početni ekran](docs/screenshots/pocetni_ekran.png)
![Glavni ekran](docs/screenshots/glavni_ekran.png)
![Detalji](docs/screenshots/detalji.png)

## Ekran detalja i izmjena stavke (Tarik Imamović)

Klik na stavku u listi otvara ekran detalja sa nazivom, kategorijom i statusom.
Sistemsko dugme Nazad i dugme "Nazad" vraćaju na listu. Dugme "Uredi" otvara isti
dijalog kao za dodavanje, ali s naslovom "Uredi zadatak", dugmetom "Sačuvaj" i
popunjenim poljima. Prazan naziv se odbija s porukom o grešci.

## Brisanje stavke s potvrdom i Poništi (Ajla Serdarević)

Klik na ikonu kante otvara dijalog "Obrisati ...?". Nakon potvrde stavka se
briše, a Snackbar "Zadatak obrisan" nudi dugme "Poništi" koje vraća stavku na
istu poziciju. Kad su sve stavke obrisane, prikazuje se poruka da je lista prazna.

### Testovi

| # | Test | Očekivano | Rezultat | Slika |
|---|------|-----------|----------|-------|
| 1 | Dodavanje s praznim nazivom | Greška, stavka se ne dodaje | Prošao | ![](docs/screenshots/test1_prazan_naziv.png) |
| 2 | 5 stavki pa rotacija | Lista ostaje ista | Prošao | Prije: ![](docs/screenshots/test2_prije_rotacije.png) Poslije: ![](docs/screenshots/test2_poslije_rotacije.png) |
| 3 | Detalji pa rotacija | Ostaje isti ekran detalja | Prošao | ![](docs/screenshots/test3_rotacija_detalji.png) |
| 4 | Detalji, Nazad, Započni | Lista se otvara bez rušenja | Prošao | ![](docs/screenshots/test4_nazad_zapocni.png) |
| 5 | Brisanje pa Poništi | Stavka se vraća na isto mjesto | Prošao | ![](docs/screenshots/test5_ponisti_brisanje.png) |
| 6 | Brisanje svih stavki | Poruka da je lista prazna | Prošao | ![](docs/screenshots/test6_prazna_lista.png) |
| 7 | Izmjena u prazan naziv | Greška, ne sprema se | Prošao | ![](docs/screenshots/test7_izmjena_greska.png) |
| 8 | Izmjena, Sačuvaj, Nazad | Novi naziv u listi | Prošao | ![](docs/screenshots/test8_izmjena_lista.png) |
| 9 | 2 označene, filter Označene, rotacija | Filter i oznake ostaju | Prošao | ![](docs/screenshots/test9_filter_oznacene.png) |

### Pronađena greška

U landscape modu dijalog za uređivanje nije prikazivao sve kategorije.
Ispravljeno dodavanjem `verticalScroll` na sadržaj dijaloga.
| 1 | Klik na kantu | Otvara se dijalog "Obrisati ...?" s dugmadima Otkaži i Obriši | Prošao | ![](docs/screenshots/brisanje_dijalog.png) |
| 2 | Obriši | Stavka nestaje, pojavljuje se Snackbar s dugmetom Poništi | Prošao | ![](docs/screenshots/brisanje_snackbar.png) |
| 3 | Poništi | Stavka se vraća na isto mjesto | Prošao | ![](docs/screenshots/brisanje_ponisti.png) |
| 4 | Brisanje svih stavki | Poruka da je lista prazna | Prošao | ![](docs/screenshots/brisanje_prazna_lista.png) |
