<img width="1920" height="1080" alt="petriEdit" src="https://github.com/user-attachments/assets/7110553f-bb8c-43e3-83da-12f4e298800e" />
<h1 align="center">Petrinetz-Analyse und Editor</h1>

<p align="center">
  <b>Programmierpraktikum im Sommersemester 2025 an der Fernuniversität Hagen</b><br>
  Christian Auhage
</p>

<p align="center">
  Java-Anwendung zur Analyse, Visualisierung und Bearbeitung von Petrinetzen
</p>

---

## Features

### Beschränktheitsanalyse

* Analyse von Petrinetzen auf Beschränktheit
* Automatische Erstellung partieller Erreichbarkeitsgraphen
* Visualisierung von Startknoten, *m* und *m'*
* Hervorhebung relevanter Pfade im Erreichbarkeitsgraphen
* Darstellung aktivierter Transitionen

### Sofort-Analyse

Die Analyse kann automatisch ausgeführt werden:

* beim Öffnen einer PNML-Datei
* nach Änderungen der Startmarkierung
* nach Änderungen im Editor-Modus

Dadurch werden Auswirkungen von Änderungen unmittelbar sichtbar.

### Integrierter Petrinetz-Editor

Der Editor ermöglicht:

* Erstellen neuer Stellen
* Erstellen neuer Transitionen
* Erstellen neuer Kanten
* Bearbeiten von IDs und Namen
* Ändern von Markenanzahlen
* Ändern von Kantengewichten
* Löschen von Elementen
* Speichern bearbeiteter PNML-Dateien

### Multiple Document Interface (MDI)

* Mehrere Petrinetze gleichzeitig öffnen
* Arbeiten mit Tabs
* Unabhängige Verzeichnisverwaltung pro Tab

### Weitere Erweiterungen

* Unterstützung von Kantengewichten
* Benennung von Kanten
* Deutsche und englische Benutzeroberfläche
* Erweiterte Fehlerbehandlung
* Erweiterte Analyseausgaben

---

## Fehlerbehandlung

Das Programm erkennt unter anderem:

* Doppelte IDs
* Unbekannte Referenzen
* Ungültige Kantenkonstellationen
* Doppelte Kanten
* Negative Markenanzahlen
* Fehlerhaft formatierte PNML-Dateien

Fehler werden sowohl im Dialogfenster als auch im Textbereich ausgegeben.

---

## Softwarearchitektur

Das Projekt basiert auf dem **Model-View-Controller (MVC)**-Entwurfsmuster.

### Model

* Petrinetze
* Stellen
* Transitionen
* Kanten
* Erreichbarkeitsgraphen

### View

* GraphStream-Darstellung
* Menüleiste
* Toolbar
* Statusleiste
* Tab-Verwaltung

### Controller

* Benutzerinteraktionen
* Editor-Funktionalität
* Analyse-Steuerung
* PNML-Parsing

---

## Verwendete Technologien

* Java
* Swing
* GraphStream
* MVC-Architektur

---

## Projektstruktur

```text
src/
├── gui/
├── main/
├── petri_model/
├── reachability_model/
├── parser/
├── adapter/
├── statics/
└── icons/
```

---

## Starten des Programms

Die Anwendung wird über die Klasse

```java
Petrinets_4187199_Auhage_Christian.java
```

gestartet.

---

## Dokumentation

Eine ausführliche Projektdokumentation befindet sich im Verzeichnis:

```text
documentation/
```

---

## Autor

**Christian Auhage**

Programmierpraktikum Sommersemester 2025
