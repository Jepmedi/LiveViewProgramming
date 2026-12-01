import java.util.AbstractMap;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

Clerk.markdown(
    
"""
# Darstellung vom spielfeld und Ausführung

für die Graphische darstellung habe ich Javascript benutzt. mein Javascript datein ist mit mein java datein mit diesem constante ` final String libPath = "views/4Gewinn/Connect4.js";`
**um das Spiel starten zu können, muss man zuerst lvp.java compilieren , ConnectView.java, Connect4.java  compilieren  , eine instance der Klasse erstellenund dann die Anweisungen folgen.

""");
Clerk.markdown(
    Text.fillOut(
"""
# Hauptkonstrktor

Hauptkonstruktor. Initialisiert das Spiel mit einer LiveView-Instanz, legt die Dimensionen des Canvas fest, lädt die Spiellogik-Bibliothek und zeigt die Benutzeroberfläche mit einer Spieleinführung an.
Ausserdem werden hier einige variablen innitialisiert
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// hconstructeur")));
Clerk.markdown(
    Text.fillOut(
"""
# Standartkonstruktor

standardkonstruktor. Ruft den Hauptkonstruktor auf,
 erstellt eine neue LiveView und zeigt anschließend die Spieleinführung an.
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// Skonstruktor")));
Clerk.markdown(
    Text.fillOut(
"""
# Board zurücksetzen

Die Methode init setzt das Spielfeld auf den Anfangszustand zurück, während reset das gesamte Spiel zurücksetzt, einschließlich der Benutzeroberfläche, und das Spielfeld neu initialisiert.
Ausserdem setzt er auch das Spiel History zurück
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// init")));
Clerk.markdown(
    Text.fillOut(
"""
# Spielernames setzen

Die Methoden setzen die Spielernamen je nach Spielmodus (zwei Spieler oder Spieler gegen KI) und geben eine passende Begrüßung aus.
die Rheihen folge des einträge bestimmt auch Die fürs Spielturn
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// Names")));
Clerk.markdown(
    Text.fillOut(
"""
# Gamemodus Auswählen

Legt den Spielmodus fest: 1 für das Spiel gegen die KI und 2 für das Spiel gegen einen anderen Spieler. Wenn ein ungültiger Modus übergeben wird, wird eine Ausnahme ausgelöst. Nach der Modusauswahl wird das Spiel zurückgesetzt.
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// mode")));

Clerk.markdown(
    Text.fillOut(
"""
# Hauptspiellogik

Die Hauptspiellogik, die den Spielzug basierend auf dem aktuellen Spielmodus steuert. Ruft entweder playki (Spiel gegen KI) oder playtwo (Spiel gegen Spieler) auf. Bei ungültigem Modus wird eine Ausnahme ausgelöst.
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// play")));
Clerk.markdown(
    Text.fillOut(
"""
# Steuert die Spiellogik gegen die KI

Überprüft, ob die angegebene Spalte gültig und nicht voll ist, platziert einen Spielstein, aktualisiert das Spielfeld,speichert der SpielZug 
im History, prüft, ob das Spiel gewonnen oder das Spielfeld voll ist, und wechselt den Zug zur KI, wenn der Spieler an der Reihe ist.
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// playki")));
Clerk.markdown(
    Text.fillOut(
"""
# Steuert die Spiellogik im Mehrspielermodus:

Überprüft, ob die angegebene Spalte gültig und nicht voll ist, platziert einen Spielstein, aktualisiert das Spielfeld,speicher den SpielZug, prüft, ob das Spiel gewonnen oder das Spielfeld voll ist, und wechselt den Zug zum nächsten Spieler.
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// playtwo")));
Clerk.markdown(
    Text.fillOut(
"""
# Zeit Steurung

kiturn()
Führt den Zug der künstlichen Intelligenz (KI) aus, indem der beste mögliche Spielzug (getBestMove()) berechnet wird, wartet 2 Sekunden (Reflexionssimulation) und spielt diesen Zug.
während breaking() Simuliert eine Pause nach einem Sieg oder einem wichtigen Ereignis, wartet 2 Sekunden, zeigt die Gewinnmeldung (drawwin()) an, wartet weitere 1,5 Sekunden und setzt anschließend das Spiel zurück (reset()).
Ausserdem afterWin1() und afterWin2() führen sich nach einem Sieg ,um Sieger zu speichern und Board reset. 
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// simul")));
Clerk.markdown(
    Text.fillOut(
"""
# Sieg prüfen

Die Methode isGewinn() prüft, ob ein Spieler durch 4 gleiche Steine eine Gewinnreihe gebildet hat. 
Dabei werden alle Felder des Spielfelds überprüft, ob eine horizontale, vertikale oder diagonale Gewinnbedingung erfüllt ist.
 Wenn eine Gewinnreihe erkannt wird, speichert die Methode die Start- und Endposition der Reihe und gibt true zurück. Andernfalls gibt sie false zurück. Leere Felder und Spielfeldgrenzen werden berücksichtigt.
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// isGewin")));
Clerk.markdown(
    Text.fillOut(
"""
# Unentschieden prüfen

prüft ob das Spiel feld voll ist und es gibt keinen Sieger 
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// draw")));
Clerk.markdown(
    Text.fillOut(
"""
# Gewinntext

Zeigt den Gewinntext auf der Benutzeroberfläche an. 
Dazu wird die Methode win() aufgerufen, um den Gewinner zu ermitteln, 
und anschließend wird der Text an die Benutzeroberfläche übergeben.
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// swin")));
Clerk.markdown(
    Text.fillOut(
"""
# Siegmeldung

Diese beiden Methoden arbeiten zusammen, um die Gewinnreihe zu identifizieren, die Indizes in verständliche Koordinaten umzuwandeln und diese Informationen an die Benutzeroberfläche zu übermitteln, um den Gewinner anzuzeigen. 
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// notif")));
Clerk.markdown(
    Text.fillOut(
"""
# Gewinner bestimmen

Bestimmt den Gewinner des Spiels (oder ob es ein Unentschieden ist) basierend auf dem aktuellen Spielstatus.
 Aktualisiert die Variable winText mit einer passenden Nachricht (z. B. Sieg oder Unentschieden).
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// win")));
Clerk.markdown(
    Text.fillOut(
"""
# Actuele Spieler

Zeigt welche spieler dran ist
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// splayer")));


Clerk.markdown(
    Text.fillOut(
"""
### History

#### 1. `void printHistory()`
- **Zweck**: Gibt die gesamte Spielhistorie in der Konsole aus.
- **Funktionsweise**:
  - Durchläuft alle Einträge in der `history`-Map.
  - Gibt jede Aktion in der Form `Move [Nummer]: [Beschreibung]` aus.

#### 2. `void savehistory(int col)`
- **Zweck**: Speichert den aktuellen Zug in der Spielhistorie.
- **Funktionsweise**:
  - Erhöht die Zugnummer (`moveNumber`).
  - Fügt einen Eintrag in die `history`-Map ein, der den aktuellen Spieler (`Player 1` oder `Player 2`) und die gewählte Spalte (`col`) beschreibt.



Diese beiden Methoden arbeiten zusammen, um die Gewinnreihe zu identifizieren, die Indizes in verständliche Koordinaten umzuwandeln und diese Informationen an die Benutzeroberfläche zu übermitteln, um den Gewinner anzuzeigen. 
```java
${0}
```
""", Text.cutOut("./Connect4.java", "// History")));


Clerk.markdown(
    Text.fillOut(
"""
#  KI-Funktionen

---

## 1. `evaluateBoard(int player)`
- **Zweck**: Bewertet das Spielfeld für einen Spieler.
- **Funktionsweise**:
  - Punkte für zentrale Positionen und mögliche Kombinationen (horizontal, vertikal, diagonal).
  - Belohnt Spieler-eigene Reihen, bestraft gegnerische Reihen.
- **Rückgabe**: Strategischer Punktestand.

---

## 2. `isMoveValid(int col)`
- **Zweck**: Prüft, ob ein Zug in der Spalte gültig ist.
- **Rückgabe**: `true`, wenn die Spalte nicht voll ist.

---

## 3. `minimax(int[] gameState, int depth, int alpha, int beta, boolean isMaximizingPlayer)`
- **Zweck**: Sucht den besten Zug durch Simulation.
- **Funktionsweise**:
  - Maximiert KI-Vorteile, minimiert gegnerische Chancen.
  - Nutzt Alpha-Beta-Pruning zur Effizienzsteigerung.
- **Rückgabe**: Bewertung des besten Szenarios.

---

## 4. `getAvailableRow(int col)`
- **Zweck**: Gibt die erste freie Zeile in einer Spalte zurück.
- **Rückgabe**: Zeilenindex oder `-1`, wenn die Spalte voll ist.

---

## 5. `getBestMove()`
- **Zweck**: Ermittelt den besten Zug.
- **Funktionsweise**:
  - Sucht nach sofortigen Gewinnen.
  - Blockiert gegnerische Gewinnmöglichkeiten.
  - Nutzt `minimax`, wenn keine direkten Züge möglich sind.
- **Rückgabe**: Spaltenindex des besten Zugs.

---

## Gesamtzusammenfassung
- **`evaluateBoard`**: Punktet das Spielfeld.
- **`isMoveValid`**: Prüft Zugmöglichkeiten.
- **`minimax`**: Simuliert optimale Szenarien.
- **`getAvailableRow`**: Findet die nächste freie Zeile.
- **`getBestMove`**: Kombiniert alle Strategien für den optimalen Zug.

```java
${0}
```
""", Text.cutOut("./Connect4.java", "// ki")));
Clerk.markdown(
    Text.fillOut(
"""
# Spielstand darstellen

Die Methode **`toString()`** erstellt eine Textdarstellung des Spielfelds:
- **`1`** wird als **`X`** (Spieler 1), **`-1`** als **`O`** (Spieler 2) und **`0`** als **`.`** (leeres Feld) angezeigt.
- Spalten werden mit **`|`** getrennt, und nach jeder Zeile wird ein Zeilenumbruch hinzugefügt.
- Gibt das Spielfeld als String zurück, um es lesbar darzustellen.

```java
${0}
```
""", Text.cutOut("./Connect4.java", "// dar")));


class Connect4 implements Clerk {// Die eindeutige ID des Spiels
    final String ID;// Breite und Höhe des Spielfelds
    final int width, height; // Pfad zur Bibliothek, die die Spiellogik enthält
    final String libPath = "views/4Gewinn/Connect4.js";// LiveView zur Kommunikation mit der Benutzeroberfläche
    LiveView view;// Der aktuelle Spielerzug (1 für Spieler 1, -1 für Spieler 2 oder KI)
    int turn = 1; // Array zur Darstellung des Spielfelds (6 Zeilen x 7 Spalten)
    int[] game = new int[6 * 7]; // Flag, das anzeigt, ob das Spiel erfolgreich beendet wurde
    boolean success = false;// Gewinner des Spiels
    String winner = "no winner";// Flag, das anzeigt, ob das Spiel unentschieden endet
    boolean draw = false;// Pseudospielzustand (für Simulationen)
    String player1Name, player2Name;// Der aktuelle Spielmodus (1: gegen KI, 2: gegen einen anderen Spieler)
    int gameMode; // Text zur Anzeige des Gewinners
    String winText; // Start- und Endkoordinaten der Gewinnreihe
    int start, end; 
    HashMap<Integer, String>history;
    int moveNumber;
    ConnectView c;

   // hconstructeur
    
    // Konstruktor zur Initialisierung des Spiels mit einer LiveView
Connect4(LiveView view) {
        init(this.game);
        this.view = view;
        this.width = 700;
        this.height = 600;
        this.history = new HashMap<>();
        this.moveNumber = 0;
        Clerk.load(view, libPath);
        ID = Clerk.getHashID(this);
        this.c = new ConnectView(view, ID);

        Clerk.write(view, "<canvas id='P4Canvas" + ID + "' width='" + this.width + "' height='" +
        this.height + "' style='border-radius:15px; box-shadow: 3px 3px 10px; border : 2px solid blue;'></canvas>");
        Clerk.script(view, "const P4" + ID + " = new Connect4(document.getElementById('P4Canvas" + ID + "'), 'P4" + ID + "');");
        c.showIntroduction();
}
    // hconstructeur

    // Skonstruktor
    
    // Standardkonstruktor, wenn keine LiveView angegeben wird
    Connect4() {
        this(Clerk.view());
        c.showIntroduction();
    }
    // Skonstruktor
      // init
    // Initialisiert das Spielfeld (setzt alle Werte auf 0)
   void init(int[] game) {
    IntStream.range(0, game.length).forEach(i -> game[i] = 0);
}


    // Setzt das Spiel zurück und startet neu
    void reset() {
        c.reset();
        init(this.game);
        history.clear();
        moveNumber = 0;
    }
    // init

     // Names

    // Setzt die Namen der Spieler (zwei Spieler)
    void setPlayerNames(String player1, String player2) {
        this.player1Name = player1;
        this.player2Name = player2;
        System.out.println("Welcome " + player1 + " and " + player2 + "!");
    }

    // Setzt den Namen eines einzelnen Spielers (für Modus gegen KI)
    void setPlayerNames(String player1) {
        this.player1Name = player1;
        System.out.println("Welcome " + player1 + "!");
    }

    // Names
    // mode
    // Legt den Spielmodus fest (1: gegen KI, 2: gegen Spieler)
    void gameMode(int mode) {
        if (mode == 1 || mode == 2) {
            this.gameMode = mode;
        } else {
            throw new IllegalArgumentException("Spielmodus ungültig");
        }
        reset();
    }

    // mode
    // play
    // Hauptspiellogik basierend auf dem Modus
    void play(int col) {
        switch (gameMode) {
            case 1 -> playki(col);
            case 2 -> playtwo(col);
            default -> throw new IllegalStateException("Game mode not set.");
        }
    }
    // play
    // playki
    // Logik für das Spielen gegen KI
    boolean playki(int col) {
        if (col < 0 || col >= 7) {
            throw new IllegalArgumentException("Ungültige Spalte: " + col);
        }
        if (game[col] != 0) { 
            c.showMessage("Column \" + col + \" is full. Please choose another column.");
            System.out.println("Column " + col + " is full. Please choose another column."); 
            return false; 
        }
        for (int row = 5; row >= 0; row--) {
            int index = row * 7 + col; 
            if (game[index] == 0) {
                game[index] = turn; 
               savehistory(col);
               c.play(turn,col);
                if (iswinn()) {
                    afterwin1();
                    return true;
                }
                if (isBoardFull()) {
                    winner = "draw";
                    drawWin();
                    try {
                        Thread.sleep(6500);
                        reset();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    return true;
                }
                turn = -turn;
                if (turn == -1) {
                   kiturn();
                    return true;
                }
                return true;
            }
        }
        return false;
    }
    // playki

    // playtwo
    // Logik für das Spielen gegen einen anderen Spieler
    boolean playtwo(int col) {
        if (col < 0 || col >= 7) {
            throw new IllegalArgumentException("Ungültige Spalte: " + col);
        }
        if (game[col] != 0) { 
            c.showMessage("Column \" + col + \" is full. Please choose another column.");
            System.out.println("Column " + col + " is full. Please choose another column."); 
            return false; 
        }
        showplayer();
        for (int row = 5; row >= 0; row--) {
            int index = row * 7 + col;
            if (game[index] == 0) {
                game[index] = turn;
                savehistory(col);
               c.play(turn,col);
                if (iswinn()) {
                    afterwin2();
                    return true;
                }
                if (isBoardFull()) {
                    winner = "draw";
                    try {
                        drawWin();
                        Thread.sleep(1500);
                        reset();
                        this.gameMode=0;
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    return true;
                }
                turn = -turn;
                return true;
            }
        }
        return false;
    }
    // playtwo
     // simul
    // KI-Spielzug ausführen
    void kiturn() {
        try {
            int bestMove = getBestMove();
            Thread.sleep(2000);
            play(bestMove);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
     
    // Methode zur Simulation des Gewinns und anschließender Unterbrechung
    void breaking() {
        try {
            Thread.sleep(2000);
            drawWin();
            Thread.sleep(6500);
            reset();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    void afterwin1(){
        winner = (turn == 1) ? "player1" : "ki";
        this.gameMode=0;
        sendWinNotification();
        try {
            Thread.sleep(2000);
            drawWin();
            Thread.sleep(6500);
            reset();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        turn = -turn;
    }
    // zug nach dem Sieg 
    void afterwin2(){
        winner = (turn == 1) ? "player1" : "player2";
        this.gameMode=0;
        sendWinNotification();
        try {
            Thread.sleep(2000);
            drawWin();
            Thread.sleep(6500);
            reset();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    // simul

    // isGewin
    // Prüft, ob ein Gewinn vorliegt
    boolean iswinn() {
        for (int index = 0; index < game.length; index++) {
            int row = index / 7; // Berechnet die aktuelle Zeile basierend auf dem Index
            int col = index % 7; // Berechnet die aktuelle Spalte basierend auf dem Index
            int player = game[index];
            if (player == 0) continue;// Wenn das Feld leer ist (Wert 0), wird der nächste Index geprüft
            if (col + 3 < 7 &&
                game[index] == player &&
                game[index + 1] == player &&
                game[index + 2] == player &&
                game[index + 3] == player) {
                this.start = index;// Speichert den Start der Gewinnreihe
                this.end = index + 3;// Speichert das Ende der Gewinnreihe
                return true;
            }
            if (row + 3 < 6 &&
                game[index] == player &&
                game[index + 7] == player &&
                game[index + 14] == player &&
                game[index + 21] == player) {
                this.start = index;
                this.end = index + 21;
                return true;
            }
            if (row + 3 < 6 && col + 3 < 7 &&
                game[index] == player &&
                game[index + 8] == player &&
                game[index + 16] == player &&
                game[index + 24] == player) {
                this.start = index;
                this.end = index + 24;
                return true;
            }
            if (row - 3 >= 0 && col + 3 < 7 &&
                game[index] == player &&
                game[index - 6] == player &&
                game[index - 12] == player &&
                game[index - 18] == player) {
                this.start = index;
                this.end = index - 18;
                return true;
            }
        }
        return false;
    }

    // isGewin

    // draw
    // Prüft, ob das Spielfeld voll ist
    boolean isBoardFull() {
        for (int cell : game) {
            if (cell == 0) return false;
        }
        return true;
    }
    // draw

    
    // swin
    // Zeichnet den Gewinntext auf die Benutzeroberfläche
    void drawWin() {
        win();
        c.drawWin(winText);
    }
    // swin
     // notif
    // Sendet die Gewinnbenachrichtigung
    void sendWinNotification() {
        int[] startCoord = indexToCoordinates(this.start);
        int[] endCoord = indexToCoordinates(this.end);
        c.drawWinnerLine( startCoord,  endCoord);
    }

    // Hilfsmethode: Konvertiert einen Index in Koordinaten
    int[] indexToCoordinates(int index) {
        int row = index / 7;
        int col = index % 7;
        return new int[] { row, col };
    }
    // notif

    // win
    // Ermittelt den Gewinner basierend auf dem aktuellen Status
    Connect4 win() {
        this.winText = switch (winner) {
            case "player1" -> player1Name + " wins!";
            case "player2" -> player2Name + " wins!";
            case "ki" -> "Computer wins!";
            case "draw" -> "The game is a draw.";
            default -> "No winner.";
        };
        return this;
    }
    // win

    // splayer
    void showplayer(){
        if(turn==1){
            System.out.println(  player1Name + " should play!");
        }else{
            System.out.println(  player2Name + " should play!");
        }
    }
  // splayer
  // History
  // methoden zum speichern des History
     void printHistory() {
        System.out.println("Game History:");
        for (Map.Entry<Integer, String> entry : history.entrySet()) {
            System.out.println("Move " + entry.getKey() + ": " + entry.getValue());
        }
    }

    void savehistory(int col){
        moveNumber++;
        history.put(moveNumber, "Player " + (turn == 1 ? "1" : "2") + " played in column " + col);
    }
  // History
    
   
    // Bewertet das Spielfeld für die KI
    int evaluateBoard(int player) {
        int score = 0;
    
        // Zentraler Bereich wird bewertet, da strategisch wichtig
        score += IntStream.range(0, 6)
                .filter(row -> game[row * 7 + 3] == player) // Überprüft die mittlere Spalte
                .map(row -> 3) // Punkte für jedes Token des Spielers in der Mitte
                .sum();
    
        // Bewertung für jede Position auf dem Brett
        score += IntStream.range(0, 6)
                .flatMap(row -> IntStream.range(0, 7)
                        .map(col -> {
                            int index = row * 7 + col;
                            int localScore = 0;
    
                            // Horizontale Überprüfung (4 aufeinanderfolgende Felder)
                            if (col + 3 < 7) {
                                int count = IntStream.range(0, 4)
                                        .map(i -> game[index + i]) // Überprüft die nächsten 4 Felder horizontal
                                        .map(value -> value == player ? 1 : (value != 0 ? -10 : 0)) // Bewertung basierend auf Inhalt
                                        .sum();
                                localScore += Math.max(0, count); // Negativer Score wird ignoriert
                            }
    
                            // Vertikale Überprüfung (4 aufeinanderfolgende Felder)
                            if (row + 3 < 6) {
                                int count = IntStream.range(0, 4)
                                        .map(i -> game[index + i * 7]) // Überprüft die nächsten 4 Felder vertikal
                                        .map(value -> value == player ? 1 : (value != 0 ? -10 : 0))
                                        .sum();
                                localScore += Math.max(0, count);
                            }
    
                            // Diagonale Überprüfung (↘ Richtung)
                            if (row + 3 < 6 && col + 3 < 7) {
                                int count = IntStream.range(0, 4)
                                        .map(i -> game[index + i * 8]) // Überprüft Diagonale ↘
                                        .map(value -> value == player ? 1 : (value != 0 ? -10 : 0))
                                        .sum();
                                localScore += Math.max(0, count);
                            }
    
                            // Diagonale Überprüfung (↗ Richtung)
                            if (row - 3 >= 0 && col + 3 < 7) {
                                int count = IntStream.range(0, 4)
                                        .map(i -> game[index - i * 6]) // Überprüft Diagonale ↗
                                        .map(value -> value == player ? 1 : (value != 0 ? -10 : 0))
                                        .sum();
                                localScore += Math.max(0, count);
                            }
    
                            return localScore; // Lokaler Score für aktuelle Position
                        }))
                .sum();
    
        return score; // Gesamtscore wird zurückgegeben
    }
    
    // Methode zur Prüfung der Gültigkeit eines Zugs
    boolean isMoveValid(int col) {
        return game[col] == 0; // Gültig, wenn das oberste Feld der Spalte leer ist
    }
    
    // Minimax-Algorithmus für die KI-Entscheidung
    int minimax(int[] gameState, int depth, int alpha, int beta, boolean isMaximizingPlayer) {
        if (iswinn()) { 
            // Spielende-Bedingung: Gewinner wird überprüft
            return isMaximizingPlayer ? -1000 : 1000; // Score abhängig vom Gewinner
        }
        if (depth == 0) {
            // Tiefe 0 erreicht: Board wird bewertet
            return evaluateBoard(isMaximizingPlayer ? -1 : 1);
        }
        if (isMaximizingPlayer) {
            int maxEval = Integer.MIN_VALUE; // Maximierungsvariable initialisieren
            for (int col = 0; col < 7; col++) {
                if (isMoveValid(col)) { // Gültigkeit des Zugs prüfen
                    int row = getAvailableRow(col); // Nächste verfügbare Zeile finden
                    gameState[row * 7 + col] = -1; // Simuliert den Zug des Maximierenden
                    int eval = minimax(gameState, depth - 1, alpha, beta, false); // Rekursion
                    gameState[row * 7 + col] = 0; // Rückgängigmachen des Zuges
                    maxEval = Math.max(maxEval, eval); // Maximale Bewertung aktualisieren
                    alpha = Math.max(alpha, eval); // Alpha-Wert aktualisieren
                    if (beta <= alpha) break; // Alpha-Beta-Pruning
                }
            }
            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE; // Minimierungsvariable initialisieren
            for (int col = 0; col < 7; col++) {
                if (isMoveValid(col)) { // Gültigkeit des Zugs prüfen
                    int row = getAvailableRow(col); // Nächste verfügbare Zeile finden
                    gameState[row * 7 + col] = 1; // Simuliert den Zug des Minimierenden
                    int eval = minimax(gameState, depth - 1, alpha, beta, true); // Rekursion
                    gameState[row * 7 + col] = 0; // Rückgängigmachen des Zuges
                    minEval = Math.min(minEval, eval); // Minimale Bewertung aktualisieren
                    beta = Math.min(beta, eval); // Beta-Wert aktualisieren
                    if (beta <= alpha) break; // Alpha-Beta-Pruning
                }
            }
            return minEval;
        }
    }
    

    // Gibt die verfügbare Zeile in einer Spalte zurück
    int getAvailableRow(int col) {
        for (int row = 5; row >= 0; row--) {
            if (game[row * 7 + col] == 0) {
                return row;
            }
        }
        return -1;
    }
    int getBestMove() {
    // Überprüfen, ob die KI sofort gewinnen kann
    int winningMove = IntStream.range(0, 7)
            .filter(this::isMoveValid)
            .filter(col -> {
                int row = getAvailableRow(col);
                game[row * 7 + col] = -1; // KI spielt diesen Zug

                boolean isWinning = iswinn(); // Prüfen, ob der Zug ein Gewinn ist
                game[row * 7 + col] = 0; // Zug zurücknehmen

                return isWinning;
            })
            .findFirst()
            .orElse(-1);

    if (winningMove != -1) {
        return winningMove; // Gewinnenden Zug sofort zurückgeben
    }

    // Überprüfen, ob der Gegner gewinnen kann, und blockieren
    int blockingMove = IntStream.range(0, 7)
            .filter(this::isMoveValid)
            .filter(col -> {
                int row = getAvailableRow(col);
                game[row * 7 + col] = 1; // Simulieren des gegnerischen Zugs

                boolean isBlocking = iswinn(); // Prüfen, ob der Gegner gewinnen würde
                game[row * 7 + col] = 0; // Zug zurücknehmen

                return isBlocking;
            })
            .findFirst()
            .orElse(-1);

    if (blockingMove != -1) {
        return blockingMove; // Blockierenden Zug zurückgeben
    }

    // Wenn kein Gewinn- oder Blockzug möglich ist, Minimax-Algorithmus verwenden
    return IntStream.range(0, 7)
            .filter(this::isMoveValid)
            .mapToObj(col -> {
                int row = getAvailableRow(col);
                game[row * 7 + col] = -1; // KI spielt diesen Zug

                // Minimax-Algorithmus mit Alpha-Beta-Pruning zur Bewertung
                int score = minimax(game, 5, Integer.MIN_VALUE, Integer.MAX_VALUE, false);
                game[row * 7 + col] = 0; // Zug zurücknehmen

                return new AbstractMap.SimpleEntry<>(col, score);
            })
            .max(Comparator.comparingInt(Map.Entry::getValue))
            .map(Map.Entry::getKey)
            .orElse(-1);
}
    // dar
    @Override
    public String toString() {
        // Methode zur Darstellung des Spielfeldes
        StringBuilder s = new StringBuilder();
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                s.append(game[row * 7 + col] == 1 ? 'X' : game[row * 7 + col] == -1 ? 'O' : '.');
                if (col < 6) {
                    s.append(" | ");
                }
            }
            s.append("\n");
        }
    
        return s.toString(); // Spielfeld als String zurückgeben
    }
    // dar
}

