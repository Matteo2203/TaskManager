# TaskManager
# 📝 Gestore di Task in Java

Un'applicazione interattiva da terminale, semplice e robusta, scritta in Java per gestire i propri impegni quotidiani. Questo progetto è stato sviluppato con particolare attenzione all'esperienza utente (UI pulita e centrata nel terminale) e alla robustezza del codice (gestione degli errori di input).

---

## 🚀 Funzionalità principali

*   **Aggiunta di Task:** Consente di inserire nuovi impegni all'interno di una lista dinamica.
*   **Visualizzazione Ordinata:** Mostra l'elenco numerato delle attività salvate a schermo, con una formattazione chiara e centrata.
*   **Rimozione Sicura:** Permette di eliminare una task specifica inserendo il numero corrispondente, mostrando prima un riepilogo di quelle attive.
*   **Interfaccia Pulita:** Grafica della console organizzata con divisori estetici e pulizia automatica dello schermo ad ogni azione per evitare accumuli di testo.
*   **A prova di errore (Input Validation):** Implementazione di controlli con blocchi `try-catch` per catturare l'inserimento accidentale di lettere o simboli al posto dei numeri, evitando il crash del programma.

---

## 🛠️ Tecnologie utilizzate

*   **Java SE** (Standard Edition)
*   `ArrayList` per la gestione dinamica e flessibile della lista dei task.
*   `Scanner` per l'interazione da tastiera.
*   Gestione delle eccezioni (`java.util.InputMismatchException`) per la validazione degli input.

---

## 💻 Come eseguire il progetto in locale

### Prerequisiti
Assicurati di avere installato sul tuo computer il **JDK** (Java Development Kit). Puoi verificare se è installato digitando nel tuo terminale:
```bash
java -version
