# Projekt3_Gruppe_6
# Bilabonnement.dk – Internt Administrationssystem

Dette projekt er et 2. semesters eksamensprojekt på datamatikeruddannelsen på EK. Applikationen er en digital prototype (MVP) udviklet til **Bilabonnement.dk**, der erstatter virksomhedens manuelle Excel-processer. 

Systemet understøtter tre interne brugergrupper:
* **Dataregistrering:** Oprettelse og administration af lejeaftaler.
* **Skade og udbedring:** Registrering af fejl og mangler samt priser på tilbageleverede biler.
* **Forretningsudviklere:** Overblik over antal udlejede biler samt samlet indtjening.

---

## Teknologier & Forudsætninger på target-maskinen

Projektet er opsat til at kunne køres direkte på en maskine med følgende installeret:
* **Java:** JDK 17
* **Database:** MySQL Server & MySQL Workbench
* **IDE:** IntelliJ IDEA (med indbygget Maven)

---

## 1. Opsætning af MySQL-bruger og gendannelse af databasen

Applikationen er konfigureret til at forbinde til databasen **`projekt3_gruppe_6_db`** med MySQL-brugeren **`F26A`** og password **`1234`**.

Følg disse trin i **MySQL Workbench** for at klargøre databasen:

### Trin A: Opret bruger (hvis den ikke allerede findes)
Hvis brugeren `F26A` endnu ikke er oprettet på target-maskinen, køres følgende SQL-kommando først i root, eller en anden
administrator bruger i MySQL Workbench:

```sql
CREATE USER IF NOT EXISTS 'F26A'@'%' IDENTIFIED BY '1234';
GRANT ALL PRIVILEGES ON *.* TO 'F26A'@'%';
FLUSH PRIVILEGES;
```

### Trin B: Opret database, tabeller og testdata

1. Klon eller download projektet fra GitHub og åbn projektmappen i **IntelliJ IDEA**.
2. Vent på, at IntelliJ/Maven automatisk downloader alle afhængigheder fra `pom.xml`.
3. Kontrollér under **File -> Project Structure -> Project**, at **SDK** er sat til **Java 17**.

SQL-scripts til gendannelse af databasen ligger i projektmappen under:
`src/main/resources/templates/sql_scripts/`

1. Åbn og kør hele filen **`DDL.sql`** (`src/main/resources/templates/sql_scripts/DDL.sql`) i MySQL Workbench. Dette opretter databasen `projekt3_gruppe_6_db` samt alle tabeller og relationer.
2. Åbn og kør derefter hele filen **`DML.sql`** (`src/main/resources/templates/sql_scripts/DML.sql`) i MySQL Workbench. Dette indsætter testdata (kunder, biler, lokationer, medarbejdere og lejeaftaler).

---

## 2. Databasekonfiguration i projektet

Projektets `src/main/resources/application.properties` er på forhånd sat op til target-maskinens standardbruger:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/projekt3_gruppe_6_db
spring.datasource.username=F26A
spring.datasource.password=1234
```

---

## 3. Sådan startes applikationen i IntelliJ IDEA

1. Find og åbn main-klassen **`EksamensprojektBilabonnementApplication`** under `src/main/java/...`.
2. Klik på den grønne **Run**-knap (eller tryk `Shift + F10`) for at starte Spring Boot-serveren.

---

## 4. Tilgå applikationen

Når konsollen i IntelliJ IDEA viser, at applikationen er startet, åbnes systemet i en webbrowser på:

**http://localhost:8080**

Systemet har tre brugerroller, som hver har adgang til forskellige funktioner. Nedenfor ses loginoplysningerne for de tre demo-brugere:

| Brugerrolle | Brugernavn | Adgangskode |
|---|---|---|
| Dataregistrering | `demo` | `demo` |
| Skade og udbedring | `demo_skade` | `demo` |
| Forretningsudvikling | `demo_forretning` | `demo` |
