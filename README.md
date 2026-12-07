# PawPal – Kartoteka pasa

## Opis projekta

PawPal je aplikacija namijenjena vođenju evidencije pasa u skloništu. Aplikacija omogućava jednostavan pregled, unos, ažuriranje, brisanje i udomljavanje pasa putem grafičkog interfejsa. Svi podaci trajno se čuvaju u MongoDB bazi podataka.

## Korištene tehnologije

- Java
- Java Swing
- MongoDB
- MongoDB Compass
- Maven
- IntelliJ IDEA
- Git i GitHub

## Funkcionalnosti aplikacije

- Prikaz svih pasa iz baze podataka
- Dodavanje novih pasa
- Brisanje pasa uz potvrdu korisnika
- Udomljavanje pasa uz promjenu statusa
- Odabir statusa i veličine putem padajućih popisa
- Automatsko osvježavanje tabele
- Izvoz podataka i statistike u TXT datoteku
- - Dnevnik aktivnosti – evidentiranje dodavanja, uređivanja, brisanja i udomljavanja pasa uz datum i vrijeme izvršavanja svake aktivnosti.

## Struktura projekta

- Dog.java – predstavlja model psa i njegove podatke.
- DatabaseConnection.java – omogućava povezivanje s MongoDB bazom.
- Main.java – omogućava korištenje aplikacije putem konzole.
- DogShelterGUI.java – sadrži grafički interfejs i njegove funkcionalnosti.
- pom.xml – sadrži Maven konfiguraciju i potrebne biblioteke.
- - activity_log.txt – automatski generisana tekstualna datoteka u kojoj se čuva dnevnik aktivnosti korisnika.

## Pokretanje aplikacije

1. Instalirati Java JDK, MongoDB i IntelliJ IDEA.
2. Otvoriti projekat u IntelliJ IDEA.
3. Učitati Maven zavisnosti.
4. Pokrenuti MongoDB server na adresi localhost:27017.
5. Pokrenuti klasu DogShelterGUI.java.

Aplikacija koristi bazu PawPal i kolekciju dogs.

## Način korištenja

Za dodavanje psa potrebno je popuniti polja za unos i kliknuti na dugme Add Dog. Odabirom psa iz tabele njegovi podaci učitavaju se u odgovarajuća polja.

Dugme Edit Dog omogućava ažuriranje podataka, Delete Dog brisanje kartona, a Adopt Dog promjenu statusa psa u Adopted.

Klikom na dugme Export podaci i statistika zapisuju se u datoteku dogs.txt.

## Historija razvoja

Projekat je razvijan postepeno u IntelliJ IDEA. Git je uključen naknadno, dok su ranije izmjene evidentirane u IntelliJ Local History.

