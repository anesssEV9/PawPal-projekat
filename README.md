PawPal Kartoteka

Ovo je moj projekat za predmet Programiranje u Javi. Aplikacija je evidencija pasa u sklonistu. Podaci se cuvaju u MongoDB bazi pa ne nestaju kad se program zatvori.

Sta je potrebno da radi

- Java (ja koristim JDK 21)
- IntelliJ IDEA
- MongoDB Community Server, mora biti pokrenut na mongodb://localhost:27017
- MongoDB Java driver (mongodb-driver-sync), dodaje se u IntelliJ preko File > Project Structure > Libraries > From Maven

Kako pokrenuti

1. Pokreni MongoDB server.
2. Otvorii projekat u IntelliJ-u.
3. Dodaj driver ako vec nije dodan.
4. Pokreni klasu Main.

Baza se zove pawpal, a kolekcija psi. Naprave se same kad se program prvi put pokrene.

Pocetni podaci

Kad je baza prazna program sam ubaci cetiri psa: Rex, Luna, Boris i Zara.

Sta program radi

- Prikaz: tabela pokazuje sve pse iz baze (ID, ime, dob, pasmina, velicina, status).
- Unesi psa: otvori se prozor gdje se upisu ime, dob, pasmina, velicina i status. Nakon spremanja tabela se osvjezi.
- Azuriraj: odaberi red u tabeli, klikni Azuriraj, polja se popune podacima tog psa, promijeni sta treba i klikni Sacuvaj. Zapis se azurira u bazi po ID-u.
- Obrisi: odaberi red, klikni Obrisi i potvrdi u prozoru. Zapis se brise iz baze. Sluzi za pogresno upisanog psa.
- Udomi psa: odaberem red i potvrdim. Status se promijeni u Udomljen, ali zapis ostaje u bazi. Ako je pas vec udomljen, program javi poruku.
- Export: napravi fajl izvjestaj.txt s brojem pasa po statusu i po velicini.
- Dnevnik: svaka radnja nad bazom (upis, azuriranje, brisanje, udomljavanje) upise se u dnevnik.log s datumom i vremenom.

Primjer izvjestaja

Ukupno pasa: 4
U sklonistu: 3
Udomljeni: 1
Na lijecenju: 0

Po velicini:
Mali: 0
Srednji: 2
Veliki: 2

Struktura projekta

- Main.java: pokrece program
- PawPal.java i PawPal.form: glavni prozor s tabelom
- unosForma.java i unosForma.form: prozor za unos i azuriranje psa
- Pas.java: klasa koja predstavlja psa
- Baza.java: sve sto radi s MongoDB-om
- Dnevnik.java: upisuje u dnevnik.log

Napomene

- Ako se program ne moze spojiti na bazu, provjeriti da li je MongoDB servis pokrenut.
- Izvjestaj i dnevnik se spremaju u glavni folder projekta.
- Dob mora biti broj, a ime ne smije biti prazno.

Autor: Anes Meškić
