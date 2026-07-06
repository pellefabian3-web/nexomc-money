# 💰 NexoMC Money Plugin

Ein professionelles Geldverwaltungs-Plugin für Paper Minecraft Server (Version 1.21.1)

## 🎯 Features

- **2 Währungssysteme:**
  - 🪙 **Coins** - Hauptwährung
  - ✨ **Premium** - Premium-Währung
- **Spieler-Geldverwaltung** mit persistenter Speicherung
- **Zahlungssystem** zwischen Spielern (/pay)
- **Admin-Befehle** für Geldverwaltung
- **JSON-Datenspeicherung** pro Spieler
- **Benutzerfreundliche Befehle**

## 📋 Befehle

### Spieler-Befehle

```
/money              - Zeige dein aktuelles Geld an
/pay <Name> <Amt>   - Zahle einem Spieler Coins
```

### Admin-Befehle

```
/admin set <Name> <Coins> <Premium>  - Setze Geld für einen Spieler
```

## 🔐 Berechtigungen

```
nexomc.money.admin  - Zugriff auf Admin-Befehle
```

## 📦 Installation

1. **JAR-Datei downloaden/erstellen**
   ```bash
   mvn clean package
   ```

2. **In `plugins/` Ordner des Servers kopieren**

3. **Server neustarten**

4. **Plugin wird beim Start aktiviert**

## 📂 Dateistruktur

```
server/
├── plugins/
│   ├── NexoMC-Money.jar
│   └── NexoMC-Money/
│       └── player-data/
│           ├── <uuid>.json
│           └── ...
```

## 💾 Datenspeicherung

Spieler-Daten werden als JSON-Dateien gespeichert:

```json
{
  "uuid": "550e8400-e29b-41d4-a716-446655440000",
  "coins": 1500.50,
  "premium": 75.25
}
```

## 🚀 Entwicklung

### Voraussetzungen
- Java 21+
- Maven 3.8+
- Paper 1.21.1 API

### Kompilieren

```bash
mvn clean package
```

Die fertige JAR-Datei liegt dann in `target/`

## 📝 Lizenz

MIT License - Frei nutzbar

---

**Entwickelt für NexoMC** 🎮