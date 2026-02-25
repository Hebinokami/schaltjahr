# Schaltjahr

Java/Maven Programm, das prüft, ob eine eingegebene Jahreszahl ein Schaltjahr ist.

## Regeln
- Durch 400 teilbar → Schaltjahr
- Durch 100 teilbar (aber nicht 400) → kein Schaltjahr (Jahrhundert)
- Durch 4 teilbar → Schaltjahr
- Sonst → kein Schaltjahr

## Starten (Maven)
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="Projekt_Schaltjahr"
