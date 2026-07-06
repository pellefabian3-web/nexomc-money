# 😂 Joke Generator Feature

## Was wurde hinzugefügt?

✅ **JokeAPI Integration** - Externe API für zufällige Witze  
✅ **JokeCommand** - Neuer Befehl `/joke`  
✅ **Asynchrone Verarbeitung** - Server wird nicht blockiert  
✅ **GSON Dependency** - JSON-Verarbeitung  

## 🎭 Verwendung

```
/joke       - Einen zufälligen Witz abrufen
/witz       - Alias
/funny      - Alias
```

## 📡 API Details

- **Service:** JokeAPI (https://jokeapi.dev/)
- **Endpoint:** https://v2.jokeapi.dev/joke/Any
- **Timeout:** 5 Sekunden
- **Format:** JSON

## 🚀 Features

- 🎲 Zufällige Witze verschiedener Kategorien
- ⏱️ Keine Server-Blockierung (Thread-basiert)
- 🔄 Single & Setup-Delivery Witze
- 🎨 Farbige Chat-Ausgabe

## 📦 Abhängigkeiten

GSON wurde zu `pom.xml` hinzugefügt für JSON-Verarbeitung.

---

**Branch:** `joke-generator`